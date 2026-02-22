# Access Instructions

## Create database

```
CREATE SCHEMA digital_skills_wales
```

## To create a database user, you must run the following SQL as the root user on your local database:

``` 
-- Create user with certain privileges
CREATE USER 'skills_wales_user'@'%' IDENTIFIED BY 'a_secure_password';

-- Grant only the necessary permissions on the database
GRANT SELECT, INSERT, UPDATE, DELETE, CREATE, CREATE VIEW, DROP ON digital_skills_wales.* TO 'skills_wales_user'@'%';

-- Refresh permissions
FLUSH PRIVILEGES

```

Then in the run configuration of the server, add the following environment variables:

DB_USERNAME=skills_wales_user;DB_PASSWORD=a_secure_password

(make sure these match what you have created above)

## Go to the URL

Currently using Port 8081 for Devops CI/CD Assessment -
http://localhost:8081/login

When https enabled - 
https://localhost:8443/login

## 1. User Access

A dummy user account is provided for testing the user-facing side of the application.

Username: robbie11

Password: user

Use these credentials to explore standard user features.

## 2. Administrator Access

An administrator account is available for accessing the admin dashboard and performing system-level actions.

Username: adminuser

Password: admin

Use this account to manage system configurations, view logs, and access administrative tools.

## 3. Team Manager Access

Three team manager accounts are provided for testing role-specific access and permissions.

Role	Username	Password
Team Manager 1	teammanager1	Password!123
Team Manager 2	teammanager2	Password!456
Team Manager 3	teammanager3	Password!789

Use these accounts to simulate team management tasks and validate permissions.

