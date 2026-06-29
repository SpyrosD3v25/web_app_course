#!/usr/bin/env bash
set -e

TOMCAT="$HOME/.local/opt/apache-tomcat-11.0.23"

"$TOMCAT/bin/catalina.sh" stop

sleep 0.1

"$TOMCAT/bin/catalina.sh" start
