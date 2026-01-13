package androidx.compose.ui.platform;

import android.content.Context;
import android.util.AttributeSet;
import v.n4;
import v.r3;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class o1 extends androidx.compose.ui.platform.a {

    /* renamed from: u, reason: collision with root package name */
    private final v.v1 f748u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f749v;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.p {

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ int f751o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i5) {
            super(2);
            this.f751o = i5;
        }

        public final void c(v.l lVar, int i5) {
            o1.this.a(lVar, v.x2.a(this.f751o | 1));
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            c((v.l) obj, ((Number) obj2).intValue());
            return i3.x.f2830a;
        }
    }

    public /* synthetic */ o1(Context context, AttributeSet attributeSet, int i5, int i6, v3.h hVar) {
        this(context, (i6 & 2) != 0 ? null : attributeSet, (i6 & 4) != 0 ? 0 : i5);
    }

    @Override // androidx.compose.ui.platform.a
    public void a(v.l lVar, int i5) {
        int i6;
        v.l lVarY = lVar.y(420213850);
        if ((i5 & 6) == 0) {
            i6 = (lVarY.o(this) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if (lVarY.i((i6 & 3) != 2, i6 & 1)) {
            if (v.v.L()) {
                v.v.U(420213850, i6, -1, "androidx.compose.ui.platform.ComposeView.Content (ComposeView.android.kt:429)");
            }
            u3.p pVar = (u3.p) this.f748u.getValue();
            if (pVar == null) {
                lVarY.M(-1238798753);
            } else {
                lVarY.M(98586082);
                pVar.f(lVarY, 0);
            }
            lVarY.z();
            if (v.v.L()) {
                v.v.T();
            }
        } else {
            lVarY.f();
        }
        r3 r3VarO = lVarY.O();
        if (r3VarO != null) {
            r3VarO.a(new a(i5));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return o1.class.getName();
    }

    @Override // androidx.compose.ui.platform.a
    protected boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f749v;
    }

    public final void setContent(u3.p pVar) {
        this.f749v = true;
        this.f748u.setValue(pVar);
        if (isAttachedToWindow()) {
            d();
        }
    }

    public o1(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.f748u = n4.c(null, null, 2, null);
    }

    protected static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }
}
