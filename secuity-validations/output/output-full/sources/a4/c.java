package a4;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final h3.d[] f63a = new h3.d[0];

    /* renamed from: b, reason: collision with root package name */
    public static final b4.u f64b = new b4.u("NULL", 0);

    public static final Object a(h3.i iVar, Object obj, Object obj2, o3.e eVar, h3.d dVar) {
        Object objG;
        Object objL = b4.a.l(iVar, obj2);
        try {
            x xVar = new x(dVar, iVar);
            if (eVar == null) {
                objG = r3.a.Q(eVar, obj, xVar);
            } else {
                p3.q.b(2, eVar);
                objG = eVar.g(obj, xVar);
            }
            b4.a.g(iVar, objL);
            if (objG == i3.a.f1753d) {
                p3.g.e(dVar, "frame");
            }
            return objG;
        } catch (Throwable th) {
            b4.a.g(iVar, objL);
            throw th;
        }
    }
}
