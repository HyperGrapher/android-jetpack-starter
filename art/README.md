# Artwork

The starter keeps artwork source files under source and Android-ready resources under app/src/main/res.

The default app mark is source/app-mark.svg. Its Android vector form is drawable/ic_launcher_foreground.xml; the monochrome form is drawable/ic_launcher_monochrome.xml. The launcher icon is an adaptive icon under mipmap-anydpi-v26, and the splash screen uses the foreground vector on the dark window background.

When replacing the mark, update both Android vectors and check the launcher icon and splash on a device. Decorative artwork should have a nearby text label or a null content description when it carries no meaning by itself.
