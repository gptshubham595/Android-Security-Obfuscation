package h2;

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class i {
    public static q0 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        q0 q0VarB = q0.b(null, rootWindowInsets);
        m0 m0Var = q0VarB.f1419a;
        m0Var.q(q0VarB);
        m0Var.d(view.getRootView());
        return q0VarB;
    }
}
