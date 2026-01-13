package k1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class y extends v3.o implements u3.p {

    /* renamed from: n, reason: collision with root package name */
    public static final y f3204n = new y();

    public y() {
        super(2);
    }

    @Override // u3.p
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final a f(a aVar, a aVar2) {
        String strB;
        i3.e eVarA;
        if (aVar == null || (strB = aVar.b()) == null) {
            strB = aVar2.b();
        }
        if (aVar == null || (eVarA = aVar.a()) == null) {
            eVarA = aVar2.a();
        }
        return new a(strB, eVarA);
    }
}
