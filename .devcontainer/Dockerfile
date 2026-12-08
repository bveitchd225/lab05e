FROM mcr.microsoft.com/devcontainers/java:1-21-bookworm

# The base image ships a Yarn apt repository whose signing key has rotated, which makes
# `apt-get update` fail and breaks the desktop-lite feature install. Yarn isn't needed here.
RUN rm -f /etc/apt/sources.list.d/yarn*.list
