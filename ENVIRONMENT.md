# Local Environment

## Commands

Build the project:

```bash
cd /home/spirosdev25/Desktop/TLSC/experiments/webappshit/project
mvn21 package
```

Start Tomcat 11:

```bash
tomcat-start
```

Stop Tomcat 11:

```bash
tomcat-stop
```

Tomcat 11 is configured on:

```text
http://localhost:8081/
```

The project WAR is:

```text
target/web-technologies-project.war
```

## Database

The provided course SQL file is:

```text
../course_resources/project_resources/Files/db/projectdb.sql
```

Run this once to create/import the local database:

```bash
./setup-database.sh
```

The script asks for your sudo password because the local MySQL root account uses
system authentication.

Default JDBC settings:

```text
URL:      jdbc:mysql://localhost:3306/projectdb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
User:     projectdb_user
Password: projectdb_pass
```
