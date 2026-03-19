# Real Editor Testing (24f-prj-scd-koderz)

24f-prj-scd-koderz created by GitHub Classroom.

**Documentation Link:** [Google Drive Workspace](https://drive.google.com/drive/folders/1vgiiVNNu4rdZ8zPzMXWer8zXl_ZS39dW?usp=sharing)

## Prerequisites
1. **Java Development Kit (JDK):** Version 8 or newer is recommended.
2. **MariaDB / MySQL Server:** Must be installed and running locally.
3. **Eclipse IDE** (Optional but recommended): To run the project directly from the workspace.

## Setup Instructions

### 1. Database Setup
The application requires a MariaDB/MySQL database named `realeditor`. Use the following SQL script to set up the required schema:

```sql
CREATE DATABASE IF NOT EXISTS realeditor;
USE realeditor;

CREATE TABLE files (
    fileId INT AUTO_INCREMENT PRIMARY KEY,
    fileName VARCHAR(255),
    fileHash VARCHAR(255),
    dateCreated TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    lastModified TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE pages (
    pageId INT AUTO_INCREMENT PRIMARY KEY,
    fileId INT,
    pageNumber INT,
    pageContent TEXT,
    FOREIGN KEY (fileId) REFERENCES files(fileId) ON DELETE CASCADE
);

CREATE TABLE transliteratedpages (
    id INT AUTO_INCREMENT PRIMARY KEY,
    pageId INT,
    transliteratedText TEXT,
    FOREIGN KEY (pageId) REFERENCES pages(pageId) ON DELETE CASCADE
);
```

### 2. Configure Database Credentials
Open the `config.properties` file in the root directory and update your database credentials accordingly:
```properties
db.url = jdbc:mariadb://localhost:3306/realeditor
db.username = root
db.password = 911911911
db.type = DAL.MariaDBDAOFactory
```

### 3. Running the Application

#### Option A: Using Eclipse IDE (Recommended)
1. Open Eclipse and select **File -> Import...**
2. Choose **General -> Existing Projects into Workspace** and select the project directory.
3. Eclipse should automatically resolve the `mariadb-java-client-3.4.1.jar` from the `resource` folder via the `.classpath` configuration.
4. Navigate to `src/Driver.java`, right-click on it, and select **Run As -> Java Application**.

#### Option B: Using Command Line
1. Open a terminal (e.g., PowerShell or Command Prompt) and navigate to the project root directory.
2. Compile the Java source files, making sure to include the MariaDB client JAR in the classpath:
   ```cmd
   javac -cp "resource/mariadb-java-client-3.4.1.jar" -d bin src/**/*.java src/*.java
   ```
   *(Note: Depending on your shell, you may need to list the directories explicitly if `**` globbing is not supported).*
   
3. Run the application starting from the `Driver` class:
   ```cmd
   java -cp "bin;resource/mariadb-java-client-3.4.1.jar" Driver
   ```
