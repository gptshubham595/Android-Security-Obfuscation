package j0;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class r0 implements m0 {

    /* renamed from: a, reason: collision with root package name */
    private final AutofillManager f2892a;

    public r0(AutofillManager autofillManager) {
        this.f2892a = autofillManager;
    }

    @Override // j0.m0
    public void a(View view, int i5, boolean z4) {
        if (Build.VERSION.SDK_INT >= 27) {
            z.f2896a.a(view, this.f2892a, i5, z4);
        }
    }

    @Override // j0.m0
    public void b(View view, int i5) {
        this.f2892a.notifyViewExited(view, i5);
    }

    @Override // j0.m0
    public void c(View view, int i5, Rect rect) {
        this.f2892a.notifyViewEntered(view, i5, rect);
    }

    @Override // j0.m0
    public void d() {
        this.f2892a.commit();
    }

    @Override // j0.m0
    public void e(View view, int i5, AutofillValue autofillValue) {
        this.f2892a.notifyValueChanged(view, i5, autofillValue);
    }
}
