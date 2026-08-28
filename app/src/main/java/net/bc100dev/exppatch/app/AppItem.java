package net.bc100dev.exppatch.app;

import java.io.File;
import java.util.ArrayList;

public class AppItem {

    private final String name;
    private final String pkgName;
    private final File appPath;
    private final File appDataPath;
    private final String version;
    private final int versionCode;

    private final boolean enabledPackage;
    private final ArrayList<PatchData> patches;
    private final boolean modifiedApp;
    private final File odexFile;
    private final boolean userApp;
    private final boolean systemApp;

    private final long appSize;
    private final ArrayList<String> permissions;

    protected AppItem(String name, String pkgName, File appPath, File appDataPath, String version, int versionCode,
                      boolean enabledPackage, ArrayList<PatchData> patches, boolean modifiedApp, File odexFile,
                      boolean userApp, boolean systemApp, long appSize, ArrayList<String> permissions) {
        this.name = name;
        this.pkgName = pkgName;
        this.appPath = appPath;
        this.appDataPath = appDataPath;
        this.version = version;
        this.versionCode = versionCode;
        this.enabledPackage = enabledPackage;
        this.patches = patches;
        this.modifiedApp = modifiedApp;
        this.odexFile = odexFile;
        this.userApp = userApp;
        this.systemApp = systemApp;
        this.appSize = appSize;
        this.permissions = permissions;
    }

    public String getName() {
        return name;
    }

    public String getPackageName() {
        return pkgName;
    }

    public File getApplicationPath() {
        return appPath;
    }

    public File getApplicationDataPath() {
        return appDataPath;
    }

    public String getVersion() {
        return version;
    }

    public int getVersionCode() {
        return versionCode;
    }

    public boolean isPackageEnabled() {
        return enabledPackage;
    }

    public boolean isAppModified() {
        return modifiedApp;
    }

    public ArrayList<PatchData> getPatches() {
        return patches;
    }

    public boolean hasOdexFile() {
        return odexFile != null;
    }

    public File getOdexFile() {
        if (odexFile == null)
            throw new RuntimeException("odex file is not present");

        return odexFile;
    }

    public boolean isInstalledByUser() {
        return userApp;
    }

    public boolean isInstalledBySystem() {
        return systemApp;
    }

    public long getApkSize() {
        return appSize;
    }

    public ArrayList<String> getPermissions() {
        return permissions;
    }
}
