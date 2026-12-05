#!/bin/bash

INFO="[\033[1;34mINFO\033[0m]"
OK="[\033[1;32mOK \033[0m]"

echo -e "$INFO Install libxmlrpc ..."
sudo apt-get -y install libxmlrpc-core-c3-dev
echo -e "$OK libxmlrpc is installed."

echo -e "$INFO Install authbind ..."
sudo apt-get -y install authbind
sudo touch /etc/authbind/byport/502
sudo chmod 777 /etc/authbind/byport/502
echo -e "$OK authbind is installed."

echo -e "$INFO Install scons ..."
sudo apt-get -y install scons
echo -e "$OK scons is installed."

echo -e "$INFO Install runit ..."
sudo apt-get -y install runit
sudo ln -sf /etc/service ~
sudo chmod 777 ~/service
echo -e "$OK runit is installed."

echo -e "$INFO Install dialog ..."
sudo apt-get -y install dialog
echo -e "$OK dialog is installed."

echo -e "$INFO If you need to install java and maven env. please Please uncomment the content below ..."

#echo -e "$INFO Install openjdk-8-jdk ..."
#sudo apt-get -y install openjdk-8-jdk
#echo -e "$OK openjdk-8-jdk is installed."

#echo -e "$INFO Environment configuration ..."
#sudo sed -i '$a export JAVA_HOME=/usr/lib/jvm/java-8-openjdk-amd64' /etc/profile
#sudo sed -i '$a export JRE_HOME=$JAVA_HOME/jre' /etc/profile
#sudo sed -i '$a export CLASSPATH=$JAVA_HOME/lib:$JRE_HOME/lib:$CLASSPATH' /etc/profile
#sudo sed -i '$a export PATH=$JAVA_HOME/bin:$JRE_HOME/bin:$PATH' /etc/profile
#echo -e "$OK Environment configuration finished."

#echo -e "$INFO Install maven ..."
## shellcheck disable=SC2034
#sudo apt-get -y install maven
#sudo sed -i '$a export MAVEN_HOME=/usr/share/maven' /etc/profile
#sudo sed -i '$a export PATH=$MAVEN_HOME/bin:$PATH' /etc/profile
#echo -e "$OK maven is installed."
