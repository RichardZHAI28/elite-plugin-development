#!/bin/bash

##############################################################################
# Bash script function
# 1. Create an ELITECO Plugin project in the user_elicos directory.
# 2. Package it into an OSGi bundle which can be directly imported into the EliRobot.
##############################################################################

# Don't modify this section. It's used to update software version.
##############################################################################
LATEST_VERSION=1.2.16.0
# BEGIN_PLUGIN_API_VERSION_VALUES
PLUGIN_API_VERSION_VALUES=(
  "1.2.16.0"
  "1.2.15.1"
  "1.2.15.0"
  "1.2.14.5"
  "1.2.14.3"
  "1.2.14.2"
  "1.2.14.0"
  "1.2.13.5"
  "1.2.13.0"
  "1.2.12.0"
  "1.2.11.0"
  "1.2.10.0"
  "1.2.9.0"
  "1.2.8.0"
  "1.2.7.0"
  "1.2.6.0"
  "1.2.5.0"
  "1.2.4.0"
  "1.2.3.0"
)
# END_PLUGIN_API_VERSION_VALUES

function updatePluginApiVersionsInfo() {
  local index=1
  local pluginApiVersion
  local dependentEliRobotVersion

  for pluginApiVersion in "${PLUGIN_API_VERSION_VALUES[@]}"; do
    dependentEliRobotVersion="${pluginApiVersion#1.}"
    PLUGIN_API_VERSIONS+=("$index" "$pluginApiVersion (Dependent EliRobot Version >= $dependentEliRobotVersion)")
    index=$((index + 1))
  done
}

function parseSelectedPluginApiVersion() {
  local versionIndex

  if [[ ! $1 =~ ^[0-9]+$ ]]; then
    return 1
  fi

  versionIndex=$(($1 - 1))
  if ((versionIndex < 0 || versionIndex >= ${#PLUGIN_API_VERSION_VALUES[@]})); then
    return 1
  fi

  NEW_API_VERSION="${PLUGIN_API_VERSION_VALUES[$versionIndex]}"
}
##############################################################################

DIR="$(cd "$(dirname "$0")" && pwd)"
cd "$DIR" || exit

INFO="[\033[1;34mINFO\033[0m]"
WARN="[\033[1;33mWARN\033[0m]"
OK="[\033[1;32mOK \033[0m]"

mkdir -p user_elicos
pushd user_elicos || exit

NEW_GROUP_ID="com.yourcompany"
NEW_ARTIFACT_ID="yourelico"
NEW_API_VERSION="$LATEST_VERSION"

if [[ -z $1 ]] || [[ "$1" != "-t" ]]; then
  # open fd
  exec 3>&1
  # Store data to $VALUES variable
  VALUES=$(dialog \
    --separator " " \
    --backtitle "ELITECO Plugin Project Creator" \
    --title "Project Configuration" \
    --form "Create a new ELITECO plugin project" \
    15 70 0 \
    "GroupId:" 1 1 "$NEW_GROUP_ID" 1 15 80 0 \
    "ArtifactID:" 2 1 "$NEW_ARTIFACT_ID" 2 15 80 0 \
    2>&1 1>&3)

  # close fd
  exec 3>&-

  # Inserting blank lines
  echo ""
  echo ""

  if [ -z "$VALUES" ]; then
    echo -e "$WARN Operation interrupted..."
    exit 1
  fi

  echo -e "$INFO Building project with parameters: ""$VALUES"

  IFS=' ' read -ra VAL_ARRAY <<<"$VALUES"

  NEW_GROUP_ID=${VAL_ARRAY[0]}
  NEW_ARTIFACT_ID=${VAL_ARRAY[1]}
fi

NEW_PACKAGE+=$NEW_GROUP_ID
NEW_PACKAGE+="."
NEW_PACKAGE+="$NEW_ARTIFACT_ID"

PLUGIN_API_VERSIONS=()
updatePluginApiVersionsInfo
# open fd
exec 3>&1
# Store data to $VALUES variable
VERSION_SEL=$(dialog --title "Specified ELITECO SDK API Version" --menu \
  "Api Versions:" 15 70 0 \
  "${PLUGIN_API_VERSIONS[@]}" \
  2>&1 1>&3)

# close fd
exec 3>&-

# Inserting blank lines
echo ""
echo ""

if [ -z "$VERSION_SEL" ]; then
  echo -e "$WARN Operation interrupted..."
  exit 1
else
  if parseSelectedPluginApiVersion "$VERSION_SEL"; then
    echo -e "$INFO Specified ELITECO SDK API Version: \033[1;33m${NEW_API_VERSION}\033[0m"
  else
    echo -e "$WARN Invalid API version selection: $VERSION_SEL"
    exit 1
  fi
fi

echo -e "$INFO Building project with parameters:"
echo -e "      \033[1;33m Package:     $NEW_PACKAGE\033[0m"
echo -e "      \033[1;33m GroupId:     $NEW_GROUP_ID\033[0m"
echo -e "      \033[1;33m ArtifactID:  $NEW_ARTIFACT_ID\033[0m"
echo -e "      \033[1;33m API Version: $NEW_API_VERSION\033[0m"
echo -e "      \033[1;33m Target Path: user_elicos/$NEW_GROUP_ID.$NEW_ARTIFACT_ID\033[0m"

mvn archetype:generate \
  -DinteractiveMode=false \
  -DarchetypeCatalog=local \
  -DarchetypeGroupId=cn.elibot.plugin \
  -DarchetypeArtifactId=archetype \
  -DarchetypeVersion="$LATEST_VERSION" \
  "-Dpackage=$NEW_PACKAGE.impl" \
  "-DgroupId=$NEW_GROUP_ID" \
  "-DartifactId=$NEW_ARTIFACT_ID" \
  "-Dapiversion=$NEW_API_VERSION"
mv "$NEW_ARTIFACT_ID" "$NEW_PACKAGE"

echo -e "$OK ELITECO Plugin is created in path user_elicos/$NEW_GROUP_ID.$NEW_ARTIFACT_ID."

popd || exit
