package a0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public class c extends e3.f {

    /* renamed from: f, reason: collision with root package name */
    public static final c f5f = new c(n.f25e, 0);

    /* renamed from: d, reason: collision with root package name */
    public final n f6d;

    /* renamed from: e, reason: collision with root package name */
    public final int f7e;

    public c(n nVar, int i4) {
        this.f6d = nVar;
        this.f7e = i4;
    }

    public final c a(Object obj, b0.a aVar) {
        m mVarU = this.f6d.u(obj != null ? obj.hashCode() : 0, 0, obj, aVar);
        return mVarU == null ? this : new c((n) mVarU.f24b, this.f7e + mVarU.f23a);
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f6d.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.f6d.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }
}
