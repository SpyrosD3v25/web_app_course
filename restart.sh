set -a
source .env
set +a

mvn clean package
rm -rf $TOMCAT/webapps/web-technologies-project*
cp target/web-technologies-project.war $TOMCAT/webapps/
./restart_tomcat.sh