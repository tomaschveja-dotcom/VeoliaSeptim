# Veolia Septim – zkušební prototyp 0.1

## Co aplikace dělá
- Samostatná Android aplikace (minimálně Android 10 / API 29).
- Při spuštění vyžádá systémové biometrické ověření (otisk prstu / obličej).
- Po ověření otevře `https://veolia.septim.cz` v zabezpečeném Chrome Custom Tab (s záložním otevřením v prohlížeči).

## Kompilace na GitHubu (přes GitHub Actions)
1. Rozbalte tento ZIP archiv (`VeoliaSeptimTest-GitHubReady.zip`).
2. Všechny soubory a složky z kořene rozbaleného archivu (včetně skryté složky `.github/workflows`) nahrajte přímo do kořene repozitáře na GitHubu (větev `main` nebo `master`).
3. V repozitáři otevřete záložku **Actions** – sestavení **Build Veolia Septim APK** se spustí automaticky (případně jej spusťte ručně tlačítkem **Run workflow**).
4. Po dokončení otevřete doběhnutý workflow a v sekci **Artifacts** stáhněte balíček **VeoliaSeptim-test-apk**, uvnitř kterého je soubor `app-debug.apk`.
