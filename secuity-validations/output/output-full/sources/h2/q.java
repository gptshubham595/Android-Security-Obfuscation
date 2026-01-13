package h2;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class q implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f1413a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q0 f1414b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q0 f1415c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1416d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f1417e;

    public q(y yVar, q0 q0Var, q0 q0Var2, int i4, View view) {
        this.f1413a = yVar;
        this.f1414b = q0Var;
        this.f1415c = q0Var2;
        this.f1416d = i4;
        this.f1417e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        y yVar;
        float f4;
        m0 m0Var;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        y yVar2 = this.f1413a;
        x xVar = yVar2.f1444a;
        xVar.e(animatedFraction);
        q0 q0Var = this.f1414b;
        m0 m0Var2 = q0Var.f1419a;
        float fC = xVar.c();
        PathInterpolator pathInterpolator = u.f1429e;
        int i4 = Build.VERSION.SDK_INT;
        e0 d0Var = i4 >= 34 ? new d0(q0Var) : i4 >= 31 ? new c0(q0Var) : i4 >= 30 ? new b0(q0Var) : i4 >= 29 ? new a0(q0Var) : new z(q0Var);
        int i5 = 1;
        while (i5 <= 512) {
            if ((this.f1416d & i5) == 0) {
                d0Var.c(i5, m0Var2.f(i5));
                yVar = yVar2;
                f4 = fC;
                m0Var = m0Var2;
            } else {
                c2.b bVarF = m0Var2.f(i5);
                c2.b bVarF2 = this.f1415c.f1419a.f(i5);
                int i6 = bVarF.f973a;
                int i7 = bVarF.f976d;
                int i8 = bVarF.f975c;
                int i9 = bVarF.f974b;
                int i10 = (int) (((i6 - bVarF2.f973a) * r13) + 0.5d);
                int i11 = (int) (((i9 - bVarF2.f974b) * r13) + 0.5d);
                yVar = yVar2;
                f4 = fC;
                int i12 = (int) (((i8 - bVarF2.f975c) * r13) + 0.5d);
                float f5 = (i7 - bVarF2.f976d) * (1.0f - fC);
                m0Var = m0Var2;
                int i13 = (int) (f5 + 0.5d);
                int iMax = Math.max(0, i6 - i10);
                int iMax2 = Math.max(0, i9 - i11);
                int iMax3 = Math.max(0, i8 - i12);
                int iMax4 = Math.max(0, i7 - i13);
                if (iMax != i10 || iMax2 != i11 || iMax3 != i12 || iMax4 != i13) {
                    bVarF = c2.b.c(iMax, iMax2, iMax3, iMax4);
                }
                d0Var.c(i5, bVarF);
            }
            i5 <<= 1;
            yVar2 = yVar;
            m0Var2 = m0Var;
            fC = f4;
        }
        u.h(this.f1417e, d0Var.b(), Collections.singletonList(yVar2));
    }
}
