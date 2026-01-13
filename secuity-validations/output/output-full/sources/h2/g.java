package h2;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class g implements View.OnApplyWindowInsetsListener {

    /* renamed from: a, reason: collision with root package name */
    public q0 f1393a = null;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f1394b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f1395c;

    public g(View view, d dVar) {
        this.f1394b = view;
        this.f1395c = dVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        q0 q0VarB = q0.b(view, windowInsets);
        int i4 = Build.VERSION.SDK_INT;
        d dVar = this.f1395c;
        if (i4 < 30) {
            h.a(windowInsets, this.f1394b);
            if (q0VarB.equals(this.f1393a)) {
                return dVar.a(view, q0VarB).a();
            }
        }
        this.f1393a = q0VarB;
        q0 q0VarA = dVar.a(view, q0VarB);
        if (i4 >= 30) {
            return q0VarA.a();
        }
        int i5 = m.f1406a;
        f.a(view);
        return q0VarA.a();
    }
}
