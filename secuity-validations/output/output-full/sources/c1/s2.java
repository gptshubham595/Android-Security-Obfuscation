package c1;

import android.view.View;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class s2 extends j3.i implements o3.e {

    /* renamed from: h, reason: collision with root package name */
    public int f830h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f831i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p3.n f832j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ v.y1 f833k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.u f834l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ t2 f835m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ View f836n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(p3.n nVar, v.y1 y1Var, androidx.lifecycle.u uVar, t2 t2Var, View view, h3.d dVar) {
        super(2, dVar);
        this.f832j = nVar;
        this.f833k = y1Var;
        this.f834l = uVar;
        this.f835m = t2Var;
        this.f836n = view;
    }

    @Override // o3.e
    public final Object g(Object obj, Object obj2) {
        return ((s2) i((h3.d) obj2, (w3.s) obj)).l(d3.n.f1059a);
    }

    @Override // j3.a
    public final h3.d i(h3.d dVar, Object obj) {
        s2 s2Var = new s2(this.f832j, this.f833k, this.f834l, this.f835m, this.f836n, dVar);
        s2Var.f831i = obj;
        return s2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [int] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v12, types: [w3.n0] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v2, types: [w3.n0] */
    /* JADX WARN: Type inference failed for: r0v4 */
    @Override // j3.a
    public final Object l(Object obj) throws Throwable {
        w3.a1 a1VarI;
        ?? r02 = this.f830h;
        t2 t2Var = this.f835m;
        androidx.lifecycle.u uVar = this.f834l;
        h3.d dVar = null;
        try {
            if (r02 == 0) {
                r3.a.M(obj);
                w3.s sVar = (w3.s) this.f831i;
                try {
                    z1 z1Var = (z1) this.f832j.f2530d;
                    if (z1Var != null) {
                        z3.z zVarA = w2.a(this.f836n.getContext().getApplicationContext());
                        z1Var.f966d.g(((Number) zVarA.getValue()).floatValue());
                        a1VarI = w3.u.i(sVar, null, new a4.z(zVarA, z1Var, dVar, 2), 3);
                    } else {
                        a1VarI = null;
                    }
                    v.y1 y1Var = this.f833k;
                    this.f831i = a1VarI;
                    this.f830h = 1;
                    Object objD = y1Var.D(this);
                    i3.a aVar = i3.a.f1753d;
                    r02 = a1VarI;
                    if (objD == aVar) {
                        return aVar;
                    }
                } catch (Throwable th) {
                    th = th;
                    r02 = 0;
                    if (r02 != 0) {
                        r02.a(null);
                    }
                    uVar.a().f(t2Var);
                    throw th;
                }
            } else {
                if (r02 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                w3.n0 n0Var = (w3.n0) this.f831i;
                r3.a.M(obj);
                r02 = n0Var;
            }
            if (r02 != 0) {
                r02.a(null);
            }
            uVar.a().f(t2Var);
            return d3.n.f1059a;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
