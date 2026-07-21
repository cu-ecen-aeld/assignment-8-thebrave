# Tell BitBake to search the local 'files/' directory
FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

# Add the .cfg file to SRC_URI
SRC_URI += "file://fragment.cfg"