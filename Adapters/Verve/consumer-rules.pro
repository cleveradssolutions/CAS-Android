-keeppackagenames net.pubnative
# Verve SDK have no consumer-rules and require keep all
# https://github.com/pubnative/pubnative-hybid-android-sdk/wiki/HyBid-Configuration#proguard
-keep class com.iab.omid.library.pubnativenet.** { *; }

# XmlParser reads/writes model fields by name via the @Attribute / @Tag / @Text annotations (when an
# annotation has no explicit value the field name is used) and instantiates the tag classes through
# Class.newInstance(). Keep only those annotated fields and the model no-arg constructors (plus the
# annotation framework); the rest of the model classes may be obfuscated.
-keep class net.pubnative.lite.sdk.vpaid.xml.** { *; }
-keep interface net.pubnative.lite.sdk.vpaid.xml.** { *; }
-keepattributes RuntimeVisibleAnnotations, AnnotationDefault
-keepclassmembers class net.pubnative.lite.sdk.** {
    @net.pubnative.lite.sdk.vpaid.xml.Attribute <fields>;
    @net.pubnative.lite.sdk.vpaid.xml.Tag <fields>;
    @net.pubnative.lite.sdk.vpaid.xml.Text <fields>;
}
-keepclassmembers class net.pubnative.lite.sdk.vpaid.models.vast.** {
    <init>();
}
