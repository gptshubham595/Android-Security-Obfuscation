package c1;

import com.example.sample.MainActivity;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class l1 extends b {

    /* renamed from: l, reason: collision with root package name */
    public final v.h1 f754l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f755m;

    public l1(MainActivity mainActivity) {
        super(mainActivity, null, 0);
        setClipChildren(false);
        setClipToPadding(false);
        setImportantForAccessibility(1);
        z zVar = new z(1, this);
        addOnAttachStateChangeListener(zVar);
        q1 q1Var = new q1(1);
        r3.a.A(this).f2059a.add(q1Var);
        this.f658h = new f2(this, zVar, q1Var, 0);
        this.f754l = v.y.k(null);
    }

    @Override // c1.b
    public final void a(v.q qVar, int i4) {
        qVar.U(420213850);
        int i5 = (qVar.f(this) ? 4 : 2) | i4;
        if (qVar.M(i5 & 1, (i5 & 3) != 2)) {
            o3.e eVar = (o3.e) this.f754l.getValue();
            if (eVar == null) {
                qVar.T(-1238798753);
            } else {
                qVar.T(98586082);
                eVar.g(qVar, 0);
            }
            qVar.n(false);
        } else {
            qVar.P();
        }
        v.r1 r1VarQ = qVar.q();
        if (r1VarQ != null) {
            r1VarQ.f3339d = new a(this, i4);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return l1.class.getName();
    }

    @Override // c1.b
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f755m;
    }

    public final void setContent(o3.e eVar) {
        this.f755m = true;
        this.f754l.setValue(eVar);
        if (isAttachedToWindow()) {
            if (this.f657g == null && !isAttachedToWindow()) {
                throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.");
            }
            c();
        }
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }
}
