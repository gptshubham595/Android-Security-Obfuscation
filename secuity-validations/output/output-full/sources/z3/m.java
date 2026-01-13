package z3;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class m extends j3.i implements o3.e {

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ int f4035h;

    @Override // o3.e
    public final Object g(Object obj, Object obj2) {
        return ((m) i((h3.d) obj2, Integer.valueOf(((Number) obj).intValue()))).l(d3.n.f1059a);
    }

    @Override // j3.a
    public final h3.d i(h3.d dVar, Object obj) {
        m mVar = new m(2, dVar);
        mVar.f4035h = ((Number) obj).intValue();
        return mVar;
    }

    @Override // j3.a
    public final Object l(Object obj) throws Throwable {
        r3.a.M(obj);
        return Boolean.valueOf(this.f4035h > 0);
    }
}
