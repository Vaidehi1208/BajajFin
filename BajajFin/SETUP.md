# Setup Guide for Webhook SQL System

## Prerequisites Installation

### 1. Install Java 17+

#### Option A: Download from Oracle
1. Visit [Oracle JDK Downloads](https://www.oracle.com/java/technologies/downloads/)
2. Download JDK 17 for Windows x64
3. Run the installer and follow the setup wizard
4. Add Java to PATH environment variable

#### Option B: Use OpenJDK (Recommended)
1. Download OpenJDK 17 from [Adoptium](https://adoptium.net/)
2. Run the installer
3. Verify installation: `java -version`

#### Option C: Use Chocolatey (Package Manager)
```powershell
# Install Chocolatey first if not installed
# Run PowerShell as Administrator
Set-ExecutionPolicy Bypass -Scope Process -Force; [System.Net.ServicePointManager]::SecurityProtocol = [System.Net.ServicePointManager]::SecurityProtocol -bor 3072; iex ((New-Object System.Net.WebClient).DownloadString('https://community.chocolatey.org/install.ps1'))

# Install Java 17
choco install openjdk17
```

### 2. Install Maven

#### Option A: Manual Installation
1. Download Maven from [Apache Maven](https://maven.apache.org/download.cgi)
2. Extract to a directory (e.g., `C:\Program Files\Apache\maven`)
3. Add Maven bin directory to PATH environment variable
4. Verify installation: `mvn -version`

#### Option B: Use Chocolatey
```powershell
choco install maven
```

#### Option C: Use SDKMAN (if using WSL)
```bash
curl -s "https://get.sdkman.io" | bash
source "$HOME/.sdkman/bin/sdkman-init.sh"
sdk install maven
```

### 3. Environment Variables Setup

#### Windows Environment Variables
1. Open System Properties → Advanced → Environment Variables
2. Add to System Variables:
   - `JAVA_HOME`: Path to Java installation (e.g., `C:\Program Files\Java\jdk-17`)
   - `MAVEN_HOME`: Path to Maven installation (e.g., `C:\Program Files\Apache\maven`)
3. Add to PATH:
   - `%JAVA_HOME%\bin`
   - `%MAVEN_HOME%\bin`

#### PowerShell Profile (Alternative)
```powershell
# Add to PowerShell profile
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17"
$env:MAVEN_HOME = "C:\Program Files\Apache\maven"
$env:PATH += ";$env:JAVA_HOME\bin;$env:MAVEN_HOME\bin"
```

### 4. Verify Installation

Open a new PowerShell window and run:
```powershell
java -version
mvn -version
```

Expected output:
```
java version "17.0.x" 2023-xx-xx
Java(TM) SE Runtime Environment (build 17.0.x+x)
Java HotSpot(TM) 64-Bit Server VM (build 17.0.x+x, mixed mode, sharing)

Apache Maven 3.9.x (xxxxx)
Maven home: C:\Program Files\Apache\maven
Java version: 17.0.x, vendor: Oracle Corporation, runtime: C:\Program Files\Java\jdk-17\jre
```

## Alternative: Use Docker

If you prefer not to install Java and Maven locally:

### 1. Install Docker Desktop
1. Download from [Docker Desktop](https://www.docker.com/products/docker-desktop/)
2. Install and restart your computer
3. Verify: `docker --version`

### 2. Build and Run with Docker
```bash
# Build the application
docker build -t webhook-sql-system .

# Run the application
docker run -p 8080:8080 webhook-sql-system
```

## Alternative: Use GitHub Codespaces

1. Fork this repository to your GitHub account
2. Click "Code" → "Codespaces" → "Create codespace on main"
3. Wait for the environment to build
4. Run the application in the codespace

## Alternative: Use WSL (Windows Subsystem for Linux)

1. Install WSL from Microsoft Store
2. Install Ubuntu or another Linux distribution
3. Follow Linux installation steps for Java and Maven
4. Clone and build the project in WSL

## Troubleshooting

### Common Issues

1. **"java is not recognized"**
   - Verify JAVA_HOME is set correctly
   - Restart PowerShell/Command Prompt
   - Check PATH includes Java bin directory

2. **"mvn is not recognized"**
   - Verify MAVEN_HOME is set correctly
   - Restart PowerShell/Command Prompt
   - Check PATH includes Maven bin directory

3. **Permission Denied**
   - Run PowerShell as Administrator
   - Check file permissions
   - Verify antivirus isn't blocking

4. **Port Already in Use**
   - Check if another application uses port 8080
   - Change port in `application.yml`
   - Kill process using the port

### Verification Commands

```powershell
# Check Java installation
where java
echo $env:JAVA_HOME

# Check Maven installation
where mvn
echo $env:MAVEN_HOME

# Check PATH
echo $env:PATH

# Test compilation
mvn clean compile

# Test packaging
mvn clean package

# Run application
mvn spring-boot:run
```

## Next Steps

After successful installation:

1. **Build the project**: `mvn clean compile`
2. **Create JAR**: `mvn clean package`
3. **Run the application**: `mvn spring-boot:run`
4. **Access the application**: http://localhost:8080
5. **Check H2 console**: http://localhost:8080/h2-console

## Support

If you encounter issues:
1. Check the troubleshooting section above
2. Verify all environment variables are set correctly
3. Restart your terminal/IDE after installation
4. Check the application logs for detailed error messages 