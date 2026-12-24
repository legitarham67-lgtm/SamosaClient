# Building & Developing Samosa 100% in the Cloud (Free)

You don't need a powerful PC, a JDK, or even Minecraft installed to build the client.
Everything below is free.

## Option A — GitHub Actions (recommended, zero setup)

GitHub gives every free account unlimited Actions minutes on public repos and
2,000 minutes/month on private repos. One build takes ~2 minutes, so that's
roughly 1,000 builds per month, free.

### 1. Put the project on GitHub

**Easiest (web only):**
1. Create an account at github.com (free).
2. Click **+ → New repository** → name it `SamosaClient` → choose **Private** → Create.
3. On the repo page click **uploading an existing file** and drag the contents of
   `SamosaClient-2.0.0-source.zip` in (unzipped first). Commit.

**Proper way (with git):**
```bash
# one-time setup, download git from git-scm.com
git init
git add .
git commit -m "Samosa 2.0.0"
git branch -M main
git remote add origin https://github.com/YOURNAME/SamosaClient.git
git push -u origin main
```

### 2. The build workflow is already included

The repo already contains `.github/workflows/build.yml`. Every push automatically:
- spins up a Linux VM on GitHub's servers,
- installs JDK 21 (Temurin) and caches Gradle,
- runs `./gradlew build`,
- uploads `SamosaClient.jar` as a downloadable artifact.

To grab the jar: open your repo → **Actions** tab → click the latest run →
download the **SamosaClient** artifact.

### 3. Publish releases

Tag a version and the workflow also creates a GitHub Release with the jar attached:
```bash
git tag v2.0.1
git push origin v2.0.1
```
Or run the workflow manually: **Actions → Build SamosaClient → Run workflow**.

### 4. Editing code in the cloud too

You never need to leave the browser:
- **github.dev** — press `.` (period) on your repo page to open VS Code in the browser.
- **Codespaces** — repo page → **Code → Codespaces → Create codespace**.
  Free tier: 120 core-hours/month (60 hours on a 2-core machine) — plenty for editing.
  The Gradle build cache persists per-codespace.

## Option B — GitLab CI (alternative)

Same idea: free.gitlab.com account, push the project, add a `.gitlab-ci.yml`.
GitHub Actions is already wired up, so Option A is simpler.

## Option C — Cloud IDEs that build directly

| Service | Free tier | Notes |
|---|---|---|
| GitHub Codespaces | 120 core-hrs/mo | Full VS Code + terminal, gradle works out of the box |
| Gitpod | 50 hrs/mo | Open repo → `./gradlew build` |
| Replit | limited | Works but slower for Gradle/Java 21 |

## What stays local

Only two things can't be free-cloud:
1. **Running the game** — Minecraft still runs on your PC. The cloud builds the jar; you drop it into your local `mods` folder.
2. **Private storage limits** — GitHub free private repos are fine for this project size (~11 MB).

## "24/7" — what that actually means

There are three different "always on" wishes, and they have very different answers:

### 1. Builds available 24/7 ✅ (already done)
GitHub Actions runs whenever you push, any time of day. Artifacts stay downloadable.
You never need your PC on to *build*.

### 2. An always-on Minecraft server with the client ✅ (possible, but read the fine print)
If you meant a **server** (e.g. your own singleplayer-ish world or a server for friends
running on a cloud box), free 24/7 options exist but are constrained:

| Service | What's free | Catch |
|---|---|---|
| **Oracle Cloud Free Tier** | up to 4 ARM cores + 24 GB RAM, always free, not a trial | The genuinely best free VPS. Real 24/7. Signup is picky (card verification, capacity issues) |
| **Google Cloud e2-micro** | 1 tiny VM free forever (us regions) | 1 GB RAM — too weak for a Minecraft server, fine for bots/tunnels |
| **AWS / Azure free tiers** | 12 months only | After 12 months it bills. Not truly free |
| **Oracle/AWS "spot" tricks** | varies | Not recommended — can be evicted anytime |

Practical free 24/7 stack: **Oracle Cloud ARM VM** + a Minecraft server jar
(vanilla/Paper for 1.21) + `screen`/`tmux` so it survives disconnects.
Note: this hosts the *server* — the Samosa jar is a **client-side** mod, players
put it in their own `mods` folder to connect; a server can't run it for them.

### 3. An always-on Minecraft **client** (the game itself playing itself) ❌
Running the actual game 24/7 in the cloud is:
- not possible for free (game needs 3-4 GB RAM + a GPU — no free tier covers that),
- against every cloud provider's terms when used for unattended automation,
- and the reason people use paid "AFK hosts" — which are paid precisely because
  free tiers forbid it.

## Honest summary

| Wish | Free 24/7? |
|---|---|
| Build the jar anytime | ✅ GitHub Actions (done) |
| Edit the code anytime | ✅ github.dev / Codespaces |
| Host a small Minecraft server always-on | ⚠️ Oracle Free Tier (real, but signup hoops) |
| Run the game/client itself unattended in the cloud | ❌ not free, and not allowed |

## Quick start checklist

- [ ] GitHub account (free)
- [ ] New **private** repo `SamosaClient`
- [ ] Upload the unzipped source (includes `.github/workflows/build.yml`)
- [ ] Actions tab → wait for the green check (~2 min)
- [ ] Download `SamosaClient.jar` from the run's artifacts
- [ ] Put it in `.minecraft/mods` with Fabric API
