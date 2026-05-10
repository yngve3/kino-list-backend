# syntax=docker/dockerfile:1

FROM eclipse-temurin:21-jdk-jammy AS build

ARG APP_MODULE
WORKDIR /workspace

COPY gradle gradle
COPY gradlew settings.gradle.kts build.gradle.kts gradle.properties ./
COPY kinolist kinolist

RUN chmod +x gradlew
RUN ./gradlew --no-daemon ":${APP_MODULE}:installDist"

FROM eclipse-temurin:21-jre-jammy AS runtime

ARG APP_MODULE
ENV APP_MODULE="${APP_MODULE}"
ENV JAVA_OPTS=""

RUN groupadd --system kinolist \
    && useradd \
        --system \
        --gid kinolist \
        --home-dir /opt/kinolist \
        --shell /usr/sbin/nologin \
        kinolist

WORKDIR /opt/kinolist

COPY --from=build /workspace/kinolist/${APP_MODULE}/build/install/${APP_MODULE}/ ./app/

RUN chown -R kinolist:kinolist /opt/kinolist

USER kinolist

EXPOSE 8080

ENTRYPOINT ["/bin/sh", "-c", "exec /opt/kinolist/app/bin/${APP_MODULE}"]

