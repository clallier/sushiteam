# -*- coding: utf8 -*-
import urllib
import sys
import zipfile
import shutil
import tempfile
import os
import time


global loc_file, loc_dir, project_name # global variable


def dlProgress(count, blockSize, totalSize):
    percent = int(count*blockSize*100/totalSize)
    sys.stdout.write("\r\n" + loc_file + "...%d%%" % percent)
    sys.stdout.flush()

def cp(fromRep, toRep, fromName):
    shutil.copy2(fromRep+fromName, "./"+toRep)

def cpTree(fromRep, toRep, treeName):
    shutil.copytree(fromRep+"/"+treeName, "./"+toRep+treeName)


rem_file = "http://libgdx.badlogicgames.com/nightlies/libgdx-nightly-latest.zip"
loc_file = "libgdx.zip"
project_name = "SushiTeam"
loc_dir = tempfile.mkdtemp()

print ("\r\n downloading");
urllib.urlretrieve(rem_file, loc_file, dlProgress);
print ("\r\n downloading done");

print ("\r\n decompressing")
zf = zipfile.ZipFile(loc_file, "r")
zf.extractall(loc_dir)
print ("\r\n decompressing done")

print ("\r\n copying")
# source dirs
root            = loc_dir+"/"
sources         = loc_dir+"/sources/"
controllers     = loc_dir+"/extensions/gdx-controllers/"
controllers_src = controllers + "sources/"
ios             = loc_dir+"/ios/"
tools           = loc_dir+"/extensions/gdx-tools/"
tools_src       = tools + "sources/"

# base project
libs = project_name+"/libs/"

cp(root,            libs, "gdx.jar")
cp(controllers,     libs, "gdx-controllers.jar")
cp(controllers_src, libs, "gdx-controllers-sources.jar")
cp(sources,         libs, "gdx-sources.jar")

# desktop project
libs = project_name+"-desktop/libs/"

cp(root,            libs, "gdx-backend-lwjgl-natives.jar")
cp(sources,         libs, "gdx-backend-lwjgl-sources.jar")
cp(root,            libs, "gdx-backend-lwjgl.jar")
cp(controllers,     libs, "gdx-controllers-desktop-natives.jar")
cp(controllers_src, libs, "gdx-controllers-desktop-sources.jar")
cp(controllers,     libs, "gdx-controllers-desktop.jar")
cp(root,            libs, "gdx-natives.jar")
cp(tools,           libs, "gdx-tools.jar")
cp(tools_src,       libs, "gdx-tools-sources.jar")

# android project
libs = project_name+"-android/libs/"

shutil.rmtree(libs, "true")
cpTree(root,    libs, "armeabi")
cpTree(root,    libs, "armeabi-v7a")
cpTree(root,    libs, "x86")
cp(sources,     libs, "gdx-backend-android-sources.jar")
cp(root,        libs, "gdx-backend-android.jar")
cp(controllers, libs, "gdx-controllers-android.jar")

# html project
libs = project_name+"-html/war/WEB-INF/lib/"

# pb : where is gwt-servlet.jar
cp(sources,         libs, "gdx-backend-gwt-sources.jar")
cp(root,            libs, "gdx-backend-gwt.jar")
cp(controllers,     libs, "gdx-controllers-gwt.jar")
cp(controllers_src, libs, "gdx-controllers-gwt-sources.jar")
cp(sources,         libs, "gdx-sources.jar")
cp(root,            libs, "gdx.jar")

# ios project
libs = project_name+"-ios/libs/ios/"

shutil.rmtree(libs, "true")
cpTree(ios,   libs, "objectal")
cp(ios,       libs, "gdx.dll")
cp(ios,       libs, "gdx.dll.mdb")
cp(ios,       libs, "gdx-backend-ios.dll")
cp(ios,       libs, "gdx-backend-ios.dll.mdb")
cp(ios,       libs, "libgdx.a")

print ("\r\n copying done")
print ("\r\n Everything is ok, do not forget to update your classpath ;)")
time.sleep(10) 
