# One-time setup: a permanent signing key

Do this once. It takes about five minutes, and it is all done on the GitHub
website — nothing is installed on your computer.

## Why bother

Every Android app has to be signed with a digital key. Right now each build
creates a brand new throwaway key, and Android refuses to install an app over a
version signed with a different key. So without this step, every update means
**uninstalling the old app first, which deletes all your saved tasks.**

With a permanent key saved in this repository's secrets, updates install straight
over the old app and your tasks stay put.

---

## Step 0 — make sure the workflows are on the main branch

GitHub only shows the **Run workflow** button for workflows that live on the
repository's default branch (usually `main`).

If this project arrived on a different branch, merge it into `main` first. On
github.com the repository will offer a **Compare & pull request** button; use it,
then press **Merge pull request**.

If the Actions tab already lists **Create a permanent signing key**, you can skip
this step.

---

## Step 1 — create the key

1. Go to the **Actions** tab of this repository.
2. In the left-hand list, click **Create a permanent signing key**.
3. On the right, click the grey **Run workflow** button, then the green
   **Run workflow** button in the little panel that drops down.
4. Wait about a minute, then refresh the page. Click into the run that appears.
5. Scroll to the bottom to the **Artifacts** section and download
   **signing-key-SAVE-THIS-PRIVATELY**.

That download is a zip file. Unzip it. It contains a file called
`READ-ME-FIRST.txt` and four small text files.

> Keep this folder somewhere private — a password manager, or a folder that is not
> shared. Anyone with this key could sign an app pretending to be yours. **It must
> never go into the repository itself.**

> The download is deleted from GitHub after one day, so save it now.

---

## Step 2 — save the four secrets

1. Go to **Settings** (the repository's own Settings, at the top right — not your
   account settings).
2. In the left-hand menu: **Secrets and variables** → **Actions**.
3. Click **New repository secret**.
4. Add each of the four below. The **Name** must be typed exactly as shown. The
   **Secret** box gets the entire contents of the matching text file from the zip.

   | Name | Value comes from |
   | --- | --- |
   | `ANDROID_KEYSTORE_BASE64` | `ANDROID_KEYSTORE_BASE64.txt` |
   | `ANDROID_KEYSTORE_PASSWORD` | `ANDROID_KEYSTORE_PASSWORD.txt` |
   | `ANDROID_KEY_ALIAS` | `ANDROID_KEY_ALIAS.txt` |
   | `ANDROID_KEY_PASSWORD` | `ANDROID_KEY_PASSWORD.txt` |

   `ANDROID_KEYSTORE_BASE64.txt` is one extremely long line. Select all of it and
   copy the whole thing. Do not add spaces or line breaks.

5. Click **Add secret** after each one. When you are done the page lists all four.

---

## Step 3 — build a fresh APK with the new key

1. Go to **Actions** → **Build Android APK** → **Run workflow** → **Run workflow**.
2. When it finishes, open the run. The summary at the top should say
   *"Signed with your permanent key."*
3. **Uninstall Task Desk from your phone one last time**, then install this new
   APK from the Releases page.

From this point on, every future update installs straight over the top and keeps
your tasks.

---

## If something goes wrong

**The build failed.** Open the red run in the Actions tab and click the failed
step to see the message. The most common cause is a mistyped secret name, or the
long `ANDROID_KEYSTORE_BASE64` value not being copied in full.

**"App not installed" on the phone.** The phone still has a version signed with a
different key. Uninstall the old app, then install again. (After Step 3 this stops
happening.)

**You lost the key folder.** Run Step 1 again to make a new one and replace the
four secrets. You will have to uninstall the app from your phone once more, so
export a backup from **Settings → Backup and restore** inside the app first.
