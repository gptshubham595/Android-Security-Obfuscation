package t3;

import v3.a0;
import v3.e;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a {
    public static final Class a(z3.b bVar) {
        n.e(bVar, "<this>");
        Class clsC = ((e) bVar).c();
        n.c(clsC, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return clsC;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final Class b(z3.b bVar) {
        n.e(bVar, "<this>");
        Class clsC = ((e) bVar).c();
        if (!clsC.isPrimitive()) {
            n.c(clsC, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
            return clsC;
        }
        String name = clsC.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    clsC = Double.class;
                    break;
                }
                break;
            case 104431:
                if (name.equals("int")) {
                    clsC = Integer.class;
                    break;
                }
                break;
            case 3039496:
                if (name.equals("byte")) {
                    clsC = Byte.class;
                    break;
                }
                break;
            case 3052374:
                if (name.equals("char")) {
                    clsC = Character.class;
                    break;
                }
                break;
            case 3327612:
                if (name.equals("long")) {
                    clsC = Long.class;
                    break;
                }
                break;
            case 3625364:
                if (name.equals("void")) {
                    clsC = Void.class;
                    break;
                }
                break;
            case 64711720:
                if (name.equals("boolean")) {
                    clsC = Boolean.class;
                    break;
                }
                break;
            case 97526364:
                if (name.equals("float")) {
                    clsC = Float.class;
                    break;
                }
                break;
            case 109413500:
                if (name.equals("short")) {
                    clsC = Short.class;
                    break;
                }
                break;
        }
        n.c(clsC, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
        return clsC;
    }

    public static final z3.b c(Class cls) {
        n.e(cls, "<this>");
        return a0.b(cls);
    }
}
