# =============================================================================
# Enterprise Appium Framework — Dockerfile
# =============================================================================
# ANDROID ONLY: iOS automation requires macOS + Xcode and cannot run in Docker.
#
# This image contains:
#   - Java 21 (Temurin) for test execution
#   - Node.js 20 + Appium 9.3.0 server
#   - UiAutomator2 driver for Android
#   - Android SDK command-line tools + ADB
#   - Maven 3.9 for build/test
#
# Build:  docker build -t appium-framework:latest .
# Run:    docker-compose up
# =============================================================================

FROM ubuntu:22.04

LABEL maintainer="QA Team"
LABEL description="Enterprise Appium Framework — Android Automation"
LABEL appium.version="9.3.0"
LABEL java.version="21"

# Prevent interactive prompts during apt installs
ENV DEBIAN_FRONTEND=noninteractive
ENV TZ=UTC

# =============================================================================
# SYSTEM DEPENDENCIES
# =============================================================================
RUN apt-get update && apt-get install -y --no-install-recommends \
    curl \
    wget \
    unzip \
    zip \
    git \
    ca-certificates \
    gnupg \
    lsb-release \
    udev \
    usbutils \
    socat \
    libgl1-mesa-glx \
    tzdata \
    && rm -rf /var/lib/apt/lists/*

# =============================================================================
# JAVA 21 (Eclipse Temurin)
# =============================================================================
RUN mkdir -p /etc/apt/keyrings \
    && wget -O - https://packages.adoptium.net/artifactory/api/gpg/key/public \
       | gpg --dearmor -o /etc/apt/keyrings/adoptium.gpg \
    && echo "deb [signed-by=/etc/apt/keyrings/adoptium.gpg] \
       https://packages.adoptium.net/artifactory/deb $(lsb_release -cs) main" \
       > /etc/apt/sources.list.d/adoptium.list \
    && apt-get update \
    && apt-get install -y temurin-21-jdk \
    && rm -rf /var/lib/apt/lists/*

ENV JAVA_HOME=/usr/lib/jvm/temurin-21-amd64
ENV PATH="${JAVA_HOME}/bin:${PATH}"

# =============================================================================
# MAVEN 3.9
# =============================================================================
ENV MAVEN_VERSION=3.9.9
ENV MAVEN_HOME=/opt/maven

RUN wget -q "https://archive.apache.org/dist/maven/maven-3/${MAVEN_VERSION}/binaries/apache-maven-${MAVEN_VERSION}-bin.tar.gz" \
       -O /tmp/maven.tar.gz \
    && tar -xzf /tmp/maven.tar.gz -C /opt \
    && mv /opt/apache-maven-${MAVEN_VERSION} ${MAVEN_HOME} \
    && rm /tmp/maven.tar.gz

ENV PATH="${MAVEN_HOME}/bin:${PATH}"

# =============================================================================
# NODE.JS 20 (LTS)
# =============================================================================
RUN curl -fsSL https://deb.nodesource.com/setup_20.x | bash - \
    && apt-get install -y nodejs \
    && rm -rf /var/lib/apt/lists/*

# =============================================================================
# APPIUM 9.3.0 + UiAutomator2 DRIVER
# =============================================================================
RUN npm install -g appium@9.3.0 \
    && appium driver install uiautomator2 \
    && npm cache clean --force

# Verify Appium installation
RUN appium --version

# =============================================================================
# ANDROID SDK (command-line tools only — no emulator in CI)
# =============================================================================
ENV ANDROID_HOME=/opt/android-sdk
ENV ANDROID_SDK_ROOT=${ANDROID_HOME}
ENV PATH="${ANDROID_HOME}/cmdline-tools/latest/bin:${ANDROID_HOME}/platform-tools:${ANDROID_HOME}/emulator:${PATH}"

ENV ANDROID_SDK_TOOLS_VERSION=11076708

RUN mkdir -p ${ANDROID_HOME}/cmdline-tools \
    && wget -q "https://dl.google.com/android/repository/commandlinetools-linux-${ANDROID_SDK_TOOLS_VERSION}_latest.zip" \
       -O /tmp/cmdline-tools.zip \
    && unzip -q /tmp/cmdline-tools.zip -d ${ANDROID_HOME}/cmdline-tools \
    && mv ${ANDROID_HOME}/cmdline-tools/cmdline-tools ${ANDROID_HOME}/cmdline-tools/latest \
    && rm /tmp/cmdline-tools.zip

# Accept SDK licenses
RUN yes | sdkmanager --licenses > /dev/null 2>&1 || true

# Install ADB + platform tools
RUN sdkmanager \
    "platform-tools" \
    "platforms;android-34" \
    "build-tools;34.0.0"

# =============================================================================
# FRAMEWORK SETUP
# =============================================================================
WORKDIR /app

# Copy POM first for Docker layer caching (dependencies won't re-download unless pom.xml changes)
COPY pom.xml .
RUN mvn dependency:go-offline -B -q

# Copy the rest of the project
COPY src ./src

# Pre-compile
RUN mvn compile -B -q

# =============================================================================
# PORTS
# =============================================================================
# 4723 — Appium server
# 8200 — UiAutomator2 system port (device 1)
# 8201 — UiAutomator2 system port (device 2)
EXPOSE 4723 8200 8201

# =============================================================================
# ENTRYPOINT
# =============================================================================
# By default starts Appium server.
# Override CMD to run tests: docker run appium-framework mvn test -Pandroid
COPY docker/entrypoint.sh /entrypoint.sh
RUN chmod +x /entrypoint.sh

ENTRYPOINT ["/entrypoint.sh"]
CMD ["server"]
