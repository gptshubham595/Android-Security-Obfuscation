package i0;

import android.util.Log;
import android.view.View;
import android.view.autofill.AutofillManager$AutofillCallback;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class h extends AutofillManager$AutofillCallback {

    /* renamed from: a, reason: collision with root package name */
    public static final h f1623a = new h();

    public final void onAutofillEvent(View view, int i4, int i5) {
        super.onAutofillEvent(view, i4, i5);
        Log.d("Autofill Status", i5 != 1 ? i5 != 2 ? i5 != 3 ? "Unknown status event." : "Autofill popup isn't shown because autofill is not available.\n\nDid you set up autofill?\n1. Go to Settings > System > Languages&input > Advanced > Autofill Service\n2. Pick a service\n\nDid you add an account?\n1. Go to Settings > System > Languages&input > Advanced\n2. Click on the settings icon next to the Autofill Service\n3. Add your account" : "Autofill popup was hidden." : "Autofill popup was shown.");
    }
}
