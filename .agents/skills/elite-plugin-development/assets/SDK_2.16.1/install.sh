#!/bin/bash
##############################################################################
# Installing archetype and ELITECO SDK API to maven repository
##############################################################################

# Don't modify this variable name. It's used to update software version.
LATEST_VERSION=1.2.16.0

INFO="[\033[1;34mINFO\033[0m]"
OK="[\033[1;32mOK  \033[0m]"

API_PATH="eliteco/"

function install() {
  file=$1
  groupId="cn.elibot"
  version=$2
  suffix="jar"
  artifactId=${file%%-$version*}
  classifier=${file##*$version}
  classifier=${classifier%%.$suffix*}
  if [[ ! -z $classifier ]]; then
    classifier=${classifier##*-}
  fi
  command="mvn install:install-file -Dfile="$API_PATH/api/$version/$file" -DgroupId=$groupId -DartifactId=$artifactId -Dversion=$version -Dpackaging=$suffix -DgeneratePom=true"
  if [[ ! -z $classifier ]]; then
    command="$command -Dclassifier=$classifier"
  fi
  command="$command -q"
  $command
}

DIR="$(cd "$(dirname "$0")" && pwd)"
cd "$DIR" || exit

#echo "Installing plugin API to maven repository..."
dirs=$(ls $API_PATH/ -l | grep ^d | awk '{print $9}')
for dir in $dirs; do
  #  echo "Installing plugin API of version '$dir' to maven repository..."
  if [[ $dir == "archetype" ]]; then
    echo -e "$INFO Installing archetype of version '$LATEST_VERSION' to maven repository..."
    mvn install:install-file -Dfile=$API_PATH/archetype/archetype-"$LATEST_VERSION".jar -DgroupId=cn.elibot.plugin -DartifactId=archetype -Dversion="$LATEST_VERSION" -Dpackaging=jar -q
    echo -e "$OK Archetype of version '$LATEST_VERSION' is installed."
  elif [[ $dir == "dependencies" ]]; then
    echo -e "$INFO Installing dependencies to maven repository..."
    mvn install:install-file -Dfile=$API_PATH/dependencies/commons-collections4-4.4.jar -DgroupId=org.apache.commons -DartifactId=commons-collections4 -Dversion=4.4 -Dpackaging=jar -q
    mvn install:install-file -Dfile=$API_PATH/dependencies/j3d-core-1.5.2.jar -DgroupId=java3d -DartifactId=j3d-core -Dversion=1.5.2 -Dpackaging=jar -q
    mvn install:install-file -Dfile=$API_PATH/dependencies/vecmath-1.5.2.jar -DgroupId=javax.vecmath -DartifactId=vecmath -Dversion=1.5.2 -Dpackaging=jar -q
    echo -e "$OK Dependent is installed."
  elif [[ $dir == "api" ]]; then
    versionDirs=$(ls $API_PATH/"$dir")
    for versionDir in $versionDirs; do
      version=$versionDir
      echo -e "$INFO Installing ELITECO SDK API of version \033[1;32m'$version'\033[0m to maven repository..."
      files=$(ls "$API_PATH/$dir/$version")
      for file in $files; do
        install "$file" "$version"
      done
      echo -e "$OK ELITECO SDK API of version \033[1;32m'$version'\033[0m is installed."
    done
  fi
done

echo -e "$INFO Update archetype-catalog."
mvn archetype:crawl
echo -e "$OK archetype-catalog is updated."
