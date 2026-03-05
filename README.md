# DevOps Practical Screening Exercise – Answers

## Part 3 — Troubleshooting Scenario

**Log snippet**

```
2026-01-15 10:22:14 ERROR Failed to load config value: secure.mode
java.lang.IllegalArgumentException: No such key 'secure.mode'
```

### 1. Top 3 things to check

1. **Configuration file**

   Check whether the property `secure.mode` exists in the configuration file such as `application.yml` or `application.properties`.

2. **Environment variables or external configuration**

   Verify if the value is expected to come from an environment variable, configuration server, or system property.

3. **Application code**

   Review the code where the property is being accessed (for example using `@Value("${secure.mode}")` or configuration binding) and confirm the key name matches the configuration file.

---

### 2. How to fix the issue

Possible ways to fix the problem:

* Add the missing configuration property to the application configuration file.

Example:

```yaml
secure:
  mode: true
```

or in properties format:

```
secure.mode=true
```

* If the value should come from an environment variable, ensure it is exported before starting the application.

* If the key name used in the code is incorrect, update it so that it matches the configuration file.

---

### 3. How to prevent this issue in the future

1. **Provide default values**

Example:

```
@Value("${secure.mode:false}")
```

This prevents the application from failing if the property is missing.

2. **Configuration validation**

Use configuration binding with validation to ensure required configuration values are present during startup.

3. **CI/CD configuration checks**

Add validation in the CI/CD pipeline to confirm required configuration keys exist before deployment.

---

## Part 4 — Basic Linux Tasks

### 1. View the last 20 lines of an application log

```bash
tail -n 20 application.log
```

---

### 2. Check if a Java process is running

```bash
ps -ef | grep java
```

or

```bash
jps -l
```

---

### 3. Export an environment variable

```bash
export BUILD_VERSION=1.0.1
```

---

### 4. Find a file named `application.yaml` anywhere on the system

```bash
find / -name application.yaml 2>/dev/null
```

This command searches the entire filesystem while suppressing permission-denied errors.
