package j0;

import android.graphics.Rect;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class f extends g0 implements k1.o, n0.g {

    /* renamed from: a, reason: collision with root package name */
    private m0 f2842a;

    /* renamed from: b, reason: collision with root package name */
    private final k1.u f2843b;

    /* renamed from: c, reason: collision with root package name */
    private final View f2844c;

    /* renamed from: d, reason: collision with root package name */
    private final l1.b f2845d;

    /* renamed from: e, reason: collision with root package name */
    private final String f2846e;

    /* renamed from: f, reason: collision with root package name */
    private Rect f2847f = new Rect();

    /* renamed from: g, reason: collision with root package name */
    private AutofillId f2848g;

    /* renamed from: h, reason: collision with root package name */
    private i.e0 f2849h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f2850i;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.r {

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ int f2852o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i5) {
            super(4);
            this.f2852o = i5;
        }

        public final void c(int i5, int i6, int i7, int i8) {
            f.this.d().c(f.this.f2844c, this.f2852o, new Rect(i5, i6, i7, i8));
        }

        @Override // u3.r
        public /* bridge */ /* synthetic */ Object m(Object obj, Object obj2, Object obj3, Object obj4) {
            c(((Number) obj).intValue(), ((Number) obj2).intValue(), ((Number) obj3).intValue(), ((Number) obj4).intValue());
            return i3.x.f2830a;
        }
    }

    public f(m0 m0Var, k1.u uVar, View view, l1.b bVar, String str) {
        this.f2842a = m0Var;
        this.f2843b = uVar;
        this.f2844c = view;
        this.f2845d = bVar;
        this.f2846e = str;
        view.setImportantForAutofill(1);
        g1.b bVarA = g1.e.a(view);
        AutofillId autofillIdA = bVarA != null ? bVarA.a() : null;
        if (autofillIdA == null) {
            a1.a.c("Required value was null.");
            throw new i3.f();
        }
        this.f2848g = autofillIdA;
        this.f2849h = new i.e0(0, 1, null);
    }

    @Override // k1.o
    public void a(k1.m mVar, k1.k kVar) {
        n1.d dVar;
        n1.d dVar2;
        k1.k kVarC = mVar.c();
        int iY = mVar.y();
        String strI = null;
        String strI2 = (kVar == null || (dVar2 = (n1.d) k1.l.a(kVar, k1.w.f3158a.n())) == null) ? null : dVar2.i();
        if (kVarC != null && (dVar = (n1.d) k1.l.a(kVarC, k1.w.f3158a.n())) != null) {
            strI = dVar.i();
        }
        boolean z4 = false;
        if (strI2 != strI) {
            if (strI2 == null) {
                this.f2842a.a(this.f2844c, iY, true);
            } else if (strI == null) {
                this.f2842a.a(this.f2844c, iY, false);
            } else if (v3.n.a((i0) k1.l.a(kVarC, k1.w.f3158a.c()), i0.f2857a.a())) {
                this.f2842a.e(this.f2844c, iY, x.f2895a.b(strI.toString()));
            }
        }
        boolean z5 = kVar != null && g.e(kVar);
        if (kVarC != null && g.e(kVarC)) {
            z4 = true;
        }
        if (z5 != z4) {
            if (z4) {
                this.f2849h.g(iY);
            } else {
                this.f2849h.r(iY);
            }
        }
    }

    @Override // n0.g
    public void b(androidx.compose.ui.focus.i iVar, androidx.compose.ui.focus.i iVar2) {
        k1.m mVarL;
        k1.k kVarC;
        k1.m mVarL2;
        k1.k kVarC2;
        if (iVar != null && (mVarL2 = d1.k.l(iVar)) != null && (kVarC2 = mVarL2.c()) != null && g.d(kVarC2)) {
            this.f2842a.b(this.f2844c, mVarL2.y());
        }
        if (iVar2 == null || (mVarL = d1.k.l(iVar2)) == null || (kVarC = mVarL.c()) == null || !g.d(kVarC)) {
            return;
        }
        int iY = mVarL.y();
        this.f2845d.e().l(iY, new a(iY));
    }

    public final m0 d() {
        return this.f2842a;
    }

    public final void e(k1.m mVar) {
        if (this.f2849h.r(mVar.y())) {
            this.f2842a.a(this.f2844c, mVar.y(), false);
        }
    }

    public final void f() {
        if (this.f2849h.c() && this.f2850i) {
            this.f2842a.d();
            this.f2850i = false;
        }
        if (this.f2849h.d()) {
            this.f2850i = true;
        }
    }

    public final void g(k1.m mVar) {
        if (this.f2849h.r(mVar.y())) {
            this.f2842a.a(this.f2844c, mVar.y(), false);
        }
    }

    public final void h(k1.m mVar) {
        k1.k kVarC = mVar.c();
        if (kVarC == null || !g.e(kVarC)) {
            return;
        }
        this.f2849h.g(mVar.y());
        this.f2842a.a(this.f2844c, mVar.y(), true);
    }

    public final void i(k1.m mVar, int i5) {
        if (this.f2849h.r(i5)) {
            this.f2842a.a(this.f2844c, i5, false);
        }
        k1.k kVarC = mVar.c();
        if (kVarC == null || !g.e(kVarC)) {
            return;
        }
        this.f2849h.g(mVar.y());
        this.f2842a.a(this.f2844c, mVar.y(), true);
    }

    public final void j(SparseArray sparseArray) {
        k1.k kVarC;
        k1.a aVar;
        u3.l lVar;
        int size = sparseArray.size();
        for (int i5 = 0; i5 < size; i5++) {
            int iKeyAt = sparseArray.keyAt(i5);
            AutofillValue autofillValueA = e.a(sparseArray.get(iKeyAt));
            x xVar = x.f2895a;
            if (xVar.e(autofillValueA)) {
                k1.m mVarA = this.f2843b.a(iKeyAt);
                if (mVarA != null && (kVarC = mVarA.c()) != null && (aVar = (k1.a) k1.l.a(kVarC, k1.j.f3109a.j())) != null && (lVar = (u3.l) aVar.a()) != null) {
                }
            } else if (xVar.c(autofillValueA)) {
                Log.w("ComposeAutofillManager", "Auto filling Date fields is not yet supported.");
            } else if (xVar.d(autofillValueA)) {
                Log.w("ComposeAutofillManager", "Auto filling dropdown lists is not yet supported.");
            } else if (xVar.f(autofillValueA)) {
                Log.w("ComposeAutofillManager", "Auto filling toggle fields are not yet supported.");
            }
        }
    }

    public final void k(ViewStructure viewStructure) {
        x xVar = x.f2895a;
        k1.m mVarC = this.f2843b.c();
        s0.a(viewStructure, mVarC, this.f2848g, this.f2846e, this.f2845d);
        i.j0 j0VarC = i.s0.c(mVarC, viewStructure);
        while (j0VarC.g()) {
            Object objR = j0VarC.r(j0VarC.f2644b - 1);
            v3.n.c(objR, "null cannot be cast to non-null type android.view.ViewStructure");
            ViewStructure viewStructure2 = (ViewStructure) objR;
            Object objR2 = j0VarC.r(j0VarC.f2644b - 1);
            v3.n.c(objR2, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsInfo");
            List listN = ((k1.m) objR2).n();
            int size = listN.size();
            for (int i5 = 0; i5 < size; i5++) {
                k1.m mVar = (k1.m) listN.get(i5);
                if (!mVar.x() && mVar.w() && mVar.v()) {
                    k1.k kVarC = mVar.c();
                    if (kVarC == null || !g.f(kVarC)) {
                        j0VarC.k(mVar);
                        j0VarC.k(viewStructure2);
                    } else {
                        ViewStructure viewStructureG = xVar.g(viewStructure2, xVar.a(viewStructure2, 1));
                        s0.a(viewStructureG, mVar, this.f2848g, this.f2846e, this.f2845d);
                        j0VarC.k(mVar);
                        j0VarC.k(viewStructureG);
                    }
                }
            }
        }
    }
}
