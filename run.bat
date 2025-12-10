@echo off
echo =======================================
echo   HYBRID FLEET MANAGEMENT - DEMARRAGE
echo =======================================
echo.

cd /d "%~dp0"

echo [1/3] Suppression anciens fichiers...
if exist target rmdir /s /q target

echo [2/3] Compilation Maven...
call mvn clean compile -q

if %errorlevel% neq 0 (
    echo ❌ Erreur de compilation
    pause
    exit /b 1
)

echo ✅ Compilation réussie!
echo.

echo [3/3] Execution...
echo.
echo ⚠️  IMPORTANT: Avant de continuer...
echo 1. Ouvrez un terminal CMD
echo 2. Executez: cd C:\Users\masmo\Downloads\activemq\apache-activemq-5.19.1\bin
echo 3. Executez: activemq.bat console
echo 4. Attendez qu'ActiveMQ soit démarré
echo 5. Revenez ici et appuyez sur Entree
echo.
pause

echo Démarrage de l'application...
echo.
mvn exec:java -Dexec.mainClass="com.hybrid.dashboard.SimpleConsoleDashboard"

pause