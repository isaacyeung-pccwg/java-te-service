## Build Reference ##
Prerequisites

    node v10+
    maven 3.6+
    
Steps

    cd insight-te-ui
    npm install && npm run build
    cd ..
    mvn clean install package
    
    The built jar is under insight-te-web/target
    
Run Directly

    cd insight-te-web
    mvn spring-boot:run
    
    check the application at http://localhost:8080/ by default.
    
## Branch ##
- feature
- develop
- master

### feature
Developer can create any feature branch from develop branch. All source code should be committed to feature branch for testing purposes. Once committed, a CI flow will be triggered. This CI flow will cover SIT deployment, unit testing and code quality check.

Notes for Development
---------------------
- To turn off SSO , set filterEnabled to true in application.yml 

### develop
This branch aims to incorporate new features through merge requests from feature branches. Codes being merged into develop branch should compile and pass all available tests. There is a scheduled daily CI flow which deploys codes from develop branch into SIT and also execute regression tests to verify code changes.

### master
Master is a highly stable branch that is always production-ready and contains the last release version of source code in production. Before UAT, develop branch should be merged into master branch through merge requests..

## CI/CD Workflow

Currently following stages are implemented in the workflow:

- compile
- sit
- quality-check


### Stage: compile
This stage include compile
> **- compile** : The maven process (mvn clean package test) will be triggered on all commit and/or code merge.

### Stage: sit
> **- build-sit** : The docker image will be built and deployed to SIT environment

### Stage: quality-check
This stage include container scan, code quality and code scan.
> **- container scan** : Scan the docker container for any possible vulnerabilities and generate container scan report for review

> **- code quality** : Generate code quality report on all commit or code merge

> **- code scan report** : Generate findbugs/spotbugs report and dependency check report for code review