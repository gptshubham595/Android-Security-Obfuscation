package h2;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import b1.d1;
import java.util.Objects;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class t implements View.OnApplyWindowInsetsListener {

    /* renamed from: a, reason: collision with root package name */
    public final p f1427a;

    /* renamed from: b, reason: collision with root package name */
    public q0 f1428b;

    public t(View view, p pVar) {
        q0 q0VarB;
        this.f1427a = pVar;
        int i4 = m.f1406a;
        q0 q0VarA = i.a(view);
        if (q0VarA != null) {
            int i5 = Build.VERSION.SDK_INT;
            q0VarB = (i5 >= 34 ? new d0(q0VarA) : i5 >= 31 ? new c0(q0VarA) : i5 >= 30 ? new b0(q0VarA) : i5 >= 29 ? new a0(q0VarA) : new z(q0VarA)).b();
        } else {
            q0VarB = null;
        }
        this.f1428b = q0VarB;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        int[] iArr;
        boolean z4;
        if (!view.isLaidOut()) {
            this.f1428b = q0.b(view, windowInsets);
            return u.j(view, windowInsets);
        }
        q0 q0VarB = q0.b(view, windowInsets);
        m0 m0Var = q0VarB.f1419a;
        if (this.f1428b == null) {
            int i4 = m.f1406a;
            this.f1428b = i.a(view);
        }
        if (this.f1428b == null) {
            this.f1428b = q0VarB;
            return u.j(view, windowInsets);
        }
        p pVarK = u.k(view);
        if (pVarK != null && Objects.equals(pVarK.f1411d, q0VarB)) {
            return u.j(view, windowInsets);
        }
        int[] iArr2 = new int[1];
        int[] iArr3 = new int[1];
        q0 q0Var = this.f1428b;
        int i5 = 1;
        while (i5 <= 512) {
            c2.b bVarF = m0Var.f(i5);
            c2.b bVarF2 = q0Var.f1419a.f(i5);
            int i6 = bVarF.f973a;
            int i7 = bVarF.f976d;
            int i8 = bVarF.f975c;
            int i9 = bVarF.f974b;
            int i10 = bVarF2.f973a;
            int i11 = bVarF2.f976d;
            int i12 = bVarF2.f975c;
            int i13 = bVarF2.f974b;
            if (i6 > i10 || i9 > i13 || i8 > i12 || i7 > i11) {
                iArr = iArr2;
                z4 = true;
            } else {
                iArr = iArr2;
                z4 = false;
            }
            if (z4 != (i6 < i10 || i9 < i13 || i8 < i12 || i7 < i11)) {
                if (z4) {
                    iArr[0] = iArr[0] | i5;
                } else {
                    iArr3[0] = iArr3[0] | i5;
                }
            }
            i5 <<= 1;
            iArr2 = iArr;
        }
        int i14 = iArr2[0];
        int i15 = iArr3[0];
        int i16 = i14 | i15;
        if (i16 == 0) {
            this.f1428b = q0VarB;
            return u.j(view, windowInsets);
        }
        q0 q0Var2 = this.f1428b;
        y yVar = new y(i16, (i14 & 8) != 0 ? u.f1429e : (i15 & 8) != 0 ? u.f1430f : (i14 & 519) != 0 ? u.f1431g : (i15 & 519) != 0 ? u.f1432h : null, (i16 & 8) != 0 ? 160L : 250L);
        yVar.f1444a.e(0.0f);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(yVar.f1444a.b());
        c2.b bVarF3 = m0Var.f(i16);
        c2.b bVarF4 = q0Var2.f1419a.f(i16);
        int iMin = Math.min(bVarF3.f973a, bVarF4.f973a);
        int i17 = bVarF3.f974b;
        int i18 = bVarF4.f974b;
        int iMin2 = Math.min(i17, i18);
        int i19 = bVarF3.f975c;
        int i20 = bVarF4.f975c;
        int iMin3 = Math.min(i19, i20);
        int i21 = bVarF3.f976d;
        int i22 = bVarF4.f976d;
        d1 d1Var = new d1(6, c2.b.c(iMin, iMin2, iMin3, Math.min(i21, i22)), c2.b.c(Math.max(bVarF3.f973a, bVarF4.f973a), Math.max(i17, i18), Math.max(i19, i20), Math.max(i21, i22)));
        u.g(view, yVar, q0VarB, false);
        duration.addUpdateListener(new q(yVar, q0VarB, q0Var2, i16, view));
        duration.addListener(new r(view, yVar));
        e eVar = new e(view, new s(view, yVar, d1Var, duration));
        view.getViewTreeObserver().addOnPreDrawListener(eVar);
        view.addOnAttachStateChangeListener(eVar);
        this.f1428b = q0VarB;
        return u.j(view, windowInsets);
    }
}
