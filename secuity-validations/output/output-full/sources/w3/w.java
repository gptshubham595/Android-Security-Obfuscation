package w3;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class w {

    /* renamed from: a, reason: collision with root package name */
    public static final x f3730a;

    static {
        String property;
        x xVar;
        int i4 = b4.v.f636a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            d4.e eVar = a0.f3649a;
            x3.c cVar = b4.o.f628a;
            x3.c cVar2 = cVar.f3763i;
            xVar = cVar;
            if (cVar == null) {
                xVar = v.f3727m;
            }
        } else {
            xVar = v.f3727m;
        }
        f3730a = xVar;
    }
}
