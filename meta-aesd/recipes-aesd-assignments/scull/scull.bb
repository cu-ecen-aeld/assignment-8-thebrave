# See https://git.yoctoproject.org/poky/tree/meta/files/common-licenses
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

# Source directory extracted from Git fetch
S = "${WORKDIR}/git/scull"

# This is where source files are brought in from.
SRC_URI =  "git://git@github.com/cu-ecen-aeld/assignment-7-thebrave;protocol=ssh;branch=main \
			file://ldd-modules \
			file://scull_load \
			file://scull_unload \
"

# Inherit both module and update-rc.d classes
inherit module update-rc.d

PV = "1.0+git${SRCPV}"
# TODO: set to reference a specific commit hash in your assignment repo
SRCREV = "c9fb9ed1cc4d3c8c3ba0c3a5b048f9f3e1026016"

EXTRA_OEMAKE += " -C ${STAGING_KERNEL_DIR} M=${S}"

# TODO: Add the aesdsocket application and any other files you need to install
# See https://git.yoctoproject.org/poky/plain/meta/conf/bitbake.conf?h=kirkstone
# FILES:${PN} += "${bindir}/aesdsocket"

# --- update-rc.d Configuration ---
# Name of the script installed in /etc/init.d/
INITSCRIPT_NAME = "ldd-modules"
# Start at priority 90, stop at priority 10 in standard runlevels
INITSCRIPT_PARAMS = "defaults 90 10"

do_install:append() {
	# TODO: Install your binaries/scripts here.
	# Be sure to install the target directory with install -d first
	# Yocto variables ${D} and ${S} are useful here, which you can read about at 
	# https://docs.yoctoproject.org/ref-manual/variables.html?highlight=workdir#term-D
	# and
	# https://docs.yoctoproject.org/ref-manual/variables.html?highlight=workdir#term-S
	# See example at https://github.com/cu-ecen-aeld/ecen5013-yocto/blob/ecen5013-hello-world/meta-ecen5013/recipes-ecen5013/ecen5013-hello-world/ecen5013-hello-world_git.bb

	install -d ${D}${sysconfdir}/init.d/
	install -d ${D}/sbin/

	install -m 0755 ${WORKDIR}/ldd-modules ${D}${sysconfdir}/init.d
	install -m 0755 ${WORKDIR}/scull_load ${D}/sbin
	install -m 0755 ${WORKDIR}/scull_unload ${D}/sbin
	install -m 0755 ${WORKDIR}/module_load ${D}/sbin
	install -m 0755 ${WORKDIR}/module_unload ${D}/sbin
}

# Package the init script into the main package ${PN}
FILES:${PN} += "${sysconfdir}/init.d/${INITSCRIPT_NAME}"
FILES:${PN} += "sbin/scull_load"
FILES:${PN} += "sbin/scull_unload"