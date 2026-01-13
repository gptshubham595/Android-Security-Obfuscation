package c4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a extends q1 implements k1, m3.d, g0 {

    /* renamed from: o, reason: collision with root package name */
    private final m3.g f1415o;

    public a(m3.g gVar, boolean z4, boolean z5) {
        super(z5);
        if (z4) {
            h0((k1) gVar.a(k1.f1445c));
        }
        this.f1415o = gVar.t(this);
    }

    protected void L0(Object obj) {
        H(obj);
    }

    public final void O0(i0 i0Var, Object obj, u3.p pVar) {
        i0Var.b(pVar, obj, this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // c4.q1
    public String P() {
        return k0.a(this) + " was cancelled";
    }

    @Override // c4.q1, c4.k1
    public boolean b() {
        return super.b();
    }

    @Override // m3.d
    public final m3.g d() {
        return this.f1415o;
    }

    @Override // c4.q1
    public final void g0(Throwable th) {
        f0.a(this.f1415o, th);
    }

    @Override // c4.g0
    public m3.g getCoroutineContext() {
        return this.f1415o;
    }

    @Override // c4.q1
    public String q0() {
        String strG = b0.g(this.f1415o);
        if (strG == null) {
            return super.q0();
        }
        return '\"' + strG + "\":" + super.q0();
    }

    @Override // m3.d
    public final void v(Object obj) {
        Object objP0 = p0(x.b(obj));
        if (objP0 == r1.f1483b) {
            return;
        }
        L0(objP0);
    }

    @Override // c4.q1
    protected final void v0(Object obj) {
        if (!(obj instanceof v)) {
            N0(obj);
        } else {
            v vVar = (v) obj;
            M0(vVar.f1500a, vVar.a());
        }
    }

    protected void N0(Object obj) {
    }

    protected void M0(Throwable th, boolean z4) {
    }
}
