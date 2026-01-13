package h2;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public class h0 extends g0 {
    public h0(q0 q0Var, WindowInsets windowInsets) {
        super(q0Var, windowInsets);
    }

    @Override // h2.m0
    public q0 a() {
        return q0.b(null, this.f1387c.consumeDisplayCutout());
    }

    @Override // h2.m0
    public c e() {
        DisplayCutout displayCutout = this.f1387c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new c(displayCutout);
    }

    @Override // h2.f0, h2.m0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return Objects.equals(this.f1387c, h0Var.f1387c) && Objects.equals(this.f1391g, h0Var.f1391g) && f0.A(this.f1392h, h0Var.f1392h);
    }

    @Override // h2.m0
    public int hashCode() {
        return this.f1387c.hashCode();
    }
}
