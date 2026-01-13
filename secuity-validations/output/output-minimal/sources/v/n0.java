package v;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class n0 extends s2 {

    /* renamed from: b, reason: collision with root package name */
    private final o0 f5394b;

    public n0(u3.l lVar) {
        super(new u3.a() { // from class: v.m0
            @Override // u3.a
            public final Object a() {
                return n0.h();
            }
        });
        this.f5394b = new o0(lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object h() {
        v.u("Unexpected call to default provider");
        throw new i3.f();
    }

    @Override // v.s2
    public t2 c(Object obj) {
        return new t2(this, obj, obj == null, null, null, null, true);
    }

    @Override // v.d0
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public o0 a() {
        return this.f5394b;
    }
}
