package u1;

import androidx.emoji2.text.f;
import v.n4;
import v.t4;
import v.v1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class m implements p {

    /* renamed from: a, reason: collision with root package name */
    private t4 f5121a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a extends f.AbstractC0018f {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ v1 f5122a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f5123b;

        a(v1 v1Var, m mVar) {
            this.f5122a = v1Var;
            this.f5123b = mVar;
        }

        @Override // androidx.emoji2.text.f.AbstractC0018f
        public void a(Throwable th) {
            this.f5123b.f5121a = q.f5128a;
        }

        @Override // androidx.emoji2.text.f.AbstractC0018f
        public void b() {
            this.f5122a.setValue(Boolean.TRUE);
            this.f5123b.f5121a = new r(true);
        }
    }

    public m() {
        this.f5121a = androidx.emoji2.text.f.g() ? c() : null;
    }

    private final t4 c() {
        androidx.emoji2.text.f fVarC = androidx.emoji2.text.f.c();
        if (fVarC.e() == 1) {
            return new r(true);
        }
        v1 v1VarC = n4.c(Boolean.FALSE, null, 2, null);
        fVarC.o(new a(v1VarC, this));
        return v1VarC;
    }

    @Override // u1.p
    public t4 a() {
        t4 t4Var = this.f5121a;
        if (t4Var != null) {
            v3.n.b(t4Var);
            return t4Var;
        }
        if (!androidx.emoji2.text.f.g()) {
            return q.f5128a;
        }
        t4 t4VarC = c();
        this.f5121a = t4VarC;
        v3.n.b(t4VarC);
        return t4VarC;
    }
}
