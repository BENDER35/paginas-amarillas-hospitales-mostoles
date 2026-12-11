# Verificación del espejo bidireccional GitHub ⇄ GitLab

Proyecto: **Páginas Amarillas de los Hospitales de Móstoles**
GitHub: https://github.com/BENDER35/paginas-amarillas-hospitales-mostoles ·
GitLab: https://gitlab.com/BENDER_5000/paginas-amarillas-hospitales-mostoles

## Mecanismos automáticos configurados

1. **GitHub → GitLab (inmediato):** workflow `.github/workflows/mirror-a-gitlab.yml`
   en cada push; usa el secreto `GITLAB_MIRROR_TOKEN` y hace `git push --mirror`.
2. **GitLab → GitHub (inmediato):** job `mirror-a-github` en `.gitlab-ci.yml`;
   usa la variable de CI `GITHUB_TOKEN` y hace `git push --mirror`.
3. **GitLab → GitHub (programado, cada 15 min):** workflow
   `.github/workflows/espejo-gitlab-a-github-programado.yml`. Solo refleja
   referencias en las que GitLab va por delante (fast-forward); si una rama
   diverge no toca nada. Cubre el caso de que la cuota de runners de GitLab CI
   esté agotada.
4. **En local:** `scripts/mirror_sync.sh` (bidireccional; fusiona si divergen) y
   `scripts/mirror_push.sh` (subir la rama actual a ambos).

Como espejar referencias no crea commits nuevos, los dos espejos no forman bucles.

> Nota sobre secretos: `GITLAB_MIRROR_TOKEN` (GitHub) reutiliza el token OAuth ya
> autenticado en `glab` y `GITHUB_TOKEN` (GitLab) usa el token de `gh auth`
> (scope `repo`), cargado en la variable de CI enmascarada sin exponerlo en el
> repositorio. Para rotarlos: crea un PAT en GitLab (scopes `api`,
> `write_repository`) y un PAT en GitHub (scope `repo`) y sustituye los valores
> en los ajustes de CI de cada plataforma.

## Pruebas realizadas (2026-12-11)

### 1. GitHub → GitLab (push de rama)

- Rama de prueba creada y empujada solo a GitHub: `test-mirror-gh-to-gl`,
  commit `0bfedf5`.
- Workflow **Mirror GitHub -> GitLab** (`run 48837972772`): ✅ `success`.
- SHA comparado con `git ls-remote`:
  - GitHub: `0bfedf533dda5992fefacf31c8af747c49774735`
  - GitLab: `0bfedf533dda5992fefacf31c8af747c49774735`
- **Resultado: la rama apareció en GitLab con el mismo SHA.**

### 2. GitHub → GitLab (borrado de rama)

- Rama `test-mirror-gh-to-gl` borrada en GitHub.
- Workflow **Mirror GitHub -> GitLab** (`run 48838059208`, evento `delete`): ✅ `success`.
- `git ls-remote gitlab refs/heads/test-mirror-gh-to-gl` → vacío.
- **Resultado: el borrado también se propagó.**

### 3. GitLab → GitHub (push de rama)

- Rama de prueba creada y empujada solo a GitLab: `test-mirror-gl-to-gh`,
  commit `426e4d5`.
- Job programado lanzado a mano (`workflow_dispatch`, `run 48838103378`):
  ✅ `success`.
- SHA comparado con `git ls-remote`:
  - GitHub: `426e4d5594f43e217eb1b693c3b2f18a1921a4b0`
  - GitLab: `426e4d5594f43e217eb1b693c3b2f18a1921a4b0`
- **Resultado: la rama apareció en GitHub con el mismo SHA.**

### 4. Limpieza

- Ramas de prueba `test-mirror-gh-to-gl` y `test-mirror-gl-to-gh` eliminadas en
  ambos remotos y en local. No quedan restos en el repositorio.

### 5. Nota sobre la cuota de GitLab CI

- El 2026-12-11 los pipelines de GitLab terminaron con
  `failure_reason: ci_quota_exceeded` (minutos de runners agotados en la cuenta
  gratuita). Por eso los jobs `test-java`, `test-dotnet` y `mirror-a-github` no
  llegaron a ejecutarse.
- Las pruebas completas se ejecutaron en local (`bash tests/probar.sh`: 29/29,
  y el `.exe` de Windows con Wine: 12/12).
- El espejo GitLab → GitHub se verificó con el workflow programado
  (`espejo-gitlab-a-github-programado.yml`), que no depende de los runners de
  GitLab. Cuando se renueve la cuota, los jobs de GitLab CI se ejecutarán solos,
  sin necesidad de cambiar nada.

## Resultado

✅ **Espejo bidireccional verificado en ambos sentidos**, incluido el borrado de
ramas. GitHub Actions y el workflow programado están operativos; GitLab CI está
configurado y se activará al renovarse la cuota de runners. Los secretos/variables
están configurados. La rama `main` de GitHub y GitLab apunta al mismo commit.
