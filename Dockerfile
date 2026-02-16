# ── Stage 1: Build ──
FROM gradle:8.12-jdk17 AS builder

WORKDIR /app

# Copy Gradle config first for dependency caching
COPY build.gradle.kts settings.gradle.kts gradle.properties ./
COPY gradle/libs.versions.toml gradle/libs.versions.toml
COPY app/build.gradle.kts app/build.gradle.kts

# Pre-download dependencies (cached layer)
RUN gradle androidDependencies --no-daemon 2>/dev/null || true

# Copy source code
COPY app/src app/src

# Build release APK and AAB
ARG BUILD_TYPE=release
RUN gradle assemble${BUILD_TYPE} bundle${BUILD_TYPE} --no-daemon

# ── Stage 2: Artifacts ──
FROM alpine:3.20 AS artifacts

RUN apk add --no-cache tree

WORKDIR /output

COPY --from=builder /app/app/build/outputs/apk/ ./apk/
COPY --from=builder /app/app/build/outputs/bundle/ ./bundle/

# List built artifacts
RUN tree /output

# Default: just keep the container alive so artifacts can be copied out
CMD ["sh", "-c", "echo 'Build artifacts:' && tree /output && echo 'Use docker cp to extract.'"]
