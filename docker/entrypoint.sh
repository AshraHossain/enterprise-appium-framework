#!/bin/bash
# =============================================================================
# Enterprise Appium Framework — Docker Entrypoint
# =============================================================================
# Usage:
#   CMD=server      → Start Appium server only
#   CMD=test        → Run tests (requires connected Android device/emulator)
#   CMD=android     → Run Android test suite
#   CMD=smoke       → Run smoke tests only
# =============================================================================

set -e

echo "=============================================="
echo " Enterprise Appium Framework"
echo " Java:   $(java -version 2>&1 | head -n1)"
echo " Node:   $(node --version)"
echo " Appium: $(appium --version)"
echo " Maven:  $(mvn --version | head -n1)"
echo "=============================================="

# Wait for ADB / device connectivity if ANDROID_SERIAL is set
if [ -n "$ANDROID_SERIAL" ]; then
    echo "Waiting for device: $ANDROID_SERIAL..."
    adb -s "$ANDROID_SERIAL" wait-for-device
    echo "Device connected: $(adb -s "$ANDROID_SERIAL" shell getprop ro.product.model)"
fi

case "$1" in
    server)
        echo "Starting Appium Server on port ${APPIUM_PORT:-4723}..."
        appium server \
            --address 0.0.0.0 \
            --port "${APPIUM_PORT:-4723}" \
            --base-path "/" \
            --log-level "${APPIUM_LOG_LEVEL:-info}" \
            --relaxed-security \
            --log-timestamp \
            --log-no-colors
        ;;

    test | android)
        echo "Running Android test suite..."
        cd /app
        mvn test -Pandroid \
            -Dappium.server.url="http://localhost" \
            -Dappium.server.port="${APPIUM_PORT:-4723}" \
            -B
        ;;

    smoke)
        echo "Running smoke tests..."
        cd /app
        mvn test -Pandroid \
            -Dcucumber.filter.tags="@smoke" \
            -Dappium.server.url="http://localhost" \
            -Dappium.server.port="${APPIUM_PORT:-4723}" \
            -B
        ;;

    regression)
        echo "Running regression tests..."
        cd /app
        mvn test -Pandroid \
            -Dcucumber.filter.tags="@regression" \
            -Dappium.server.url="http://localhost" \
            -Dappium.server.port="${APPIUM_PORT:-4723}" \
            -B
        ;;

    bash)
        exec bash
        ;;

    *)
        echo "Executing custom command: $@"
        exec "$@"
        ;;
esac
