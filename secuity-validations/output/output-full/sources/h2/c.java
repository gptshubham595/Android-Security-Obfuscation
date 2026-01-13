package h2;

import android.os.Build;
import android.view.DisplayCutout;
import java.util.Objects;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final DisplayCutout f1376a;

    public c(DisplayCutout displayCutout) {
        this.f1376a = displayCutout;
    }

    public final c2.b a() {
        return Build.VERSION.SDK_INT >= 30 ? c2.b.d(e1.d.b(this.f1376a)) : c2.b.f972e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f1376a, ((c) obj).f1376a);
    }

    public final int hashCode() {
        return this.f1376a.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f1376a + "}";
    }
}
