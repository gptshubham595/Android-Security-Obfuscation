package j0;

import android.util.Log;
import android.view.View;
import android.view.autofill.AutofillManager$AutofillCallback;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class f0 extends AutofillManager$AutofillCallback {

    /* renamed from: a, reason: collision with root package name */
    public static final f0 f2853a = new f0();

    /* renamed from: b, reason: collision with root package name */
    public static final int f2854b = 8;

    private f0() {
    }

    public final void a(d dVar) {
        dVar.a().registerCallback(c0.a(this));
    }

    public final void b(d dVar) {
        dVar.a().unregisterCallback(c0.a(this));
    }

    public void onAutofillEvent(View view, int i5, int i6) {
        super.onAutofillEvent(view, i5, i6);
        Log.d("Autofill Status", i6 != 1 ? i6 != 2 ? i6 != 3 ? "Unknown status event." : "Autofill popup isn't shown because autofill is not available.\n\nDid you set up autofill?\n1. Go to Settings > System > Languages&input > Advanced > Autofill Service\n2. Pick a service\n\nDid you add an account?\n1. Go to Settings > System > Languages&input > Advanced\n2. Click on the settings icon next to the Autofill Service\n3. Add your account" : "Autofill popup was hidden." : "Autofill popup was shown.");
    }
}
