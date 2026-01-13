package j0;

import android.view.View;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class d implements k {

    /* renamed from: a, reason: collision with root package name */
    private final View f2838a;

    /* renamed from: b, reason: collision with root package name */
    private final h0 f2839b;

    /* renamed from: c, reason: collision with root package name */
    private final AutofillManager f2840c;

    /* renamed from: d, reason: collision with root package name */
    private AutofillId f2841d;

    public d(View view, h0 h0Var) {
        this.f2838a = view;
        this.f2839b = h0Var;
        AutofillManager autofillManagerA = b.a(view.getContext().getSystemService(a.a()));
        if (autofillManagerA == null) {
            throw new IllegalStateException("Autofill service could not be located.");
        }
        this.f2840c = autofillManagerA;
        view.setImportantForAutofill(1);
        g1.b bVarA = g1.e.a(view);
        AutofillId autofillIdA = bVarA != null ? bVarA.a() : null;
        if (autofillIdA != null) {
            this.f2841d = autofillIdA;
        } else {
            a1.a.c("Required value was null.");
            throw new i3.f();
        }
    }

    public final AutofillManager a() {
        return this.f2840c;
    }

    public final h0 b() {
        return this.f2839b;
    }

    public final AutofillId c() {
        return this.f2841d;
    }

    public final View d() {
        return this.f2838a;
    }
}
