@echo off
echo ========================================
echo    API de Gestao de Projetos
echo ========================================
echo.
echo Verificando se o MySQL esta rodando...
echo.

REM Verificar se o MySQL esta rodando
sc query MySQL80 > nul 2>&1
if %errorlevel% equ 0 (
    echo MySQL encontrado! Verificando status...
    sc query MySQL80 | find "RUNNING" > nul
    if %errorlevel% equ 0 (
        echo MySQL esta rodando!
    ) else (
        echo MySQL nao esta rodando. Tentando iniciar...
        net start MySQL80
        if %errorlevel% neq 0 (
            echo ERRO: Nao foi possivel iniciar o MySQL.
            echo Verifique se o MySQL esta instalado e configurado.
            pause
            exit /b 1
        )
    )
) else (
    echo MySQL nao encontrado. Verifique se esta instalado.
    echo.
    echo Para instalar o MySQL:
    echo 1. Baixe o MySQL Installer: https://dev.mysql.com/downloads/installer/
    echo 2. Instale o MySQL Server
    echo 3. Configure a senha do root (ou deixe em branco)
    echo.
    pause
    exit /b 1
)

echo.
echo Verificando se a porta 8080 esta livre...
netstat -ano | find ":8080" > nul
if %errorlevel% equ 0 (
    echo ERRO: Porta 8080 esta em uso!
    echo Tentando usar porta 8081...
    set SERVER_PORT=8081
) else (
    echo Porta 8080 esta livre!
    set SERVER_PORT=8080
)

echo.
echo Iniciando a aplicacao...
echo.

REM Limpar e compilar o projeto
echo Limpando projeto anterior...
call mvnw.cmd clean

REM Executar a aplicacao
echo Iniciando aplicacao na porta %SERVER_PORT%...
call mvnw.cmd spring-boot:run -Dspring-boot.run.arguments="--server.port=%SERVER_PORT%"

echo.
echo ========================================
echo    Aplicacao finalizada
echo ========================================
pause 