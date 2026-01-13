package b;

import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f261a = new LinkedHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f262b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f263c;

    /* renamed from: d, reason: collision with root package name */
    public final transient LinkedHashMap f264d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f265e;

    /* renamed from: f, reason: collision with root package name */
    public final Bundle f266f;

    public i() {
        new LinkedHashMap();
        this.f263c = new ArrayList();
        this.f264d = new LinkedHashMap();
        this.f265e = new LinkedHashMap();
        this.f266f = new Bundle();
    }

    public final boolean a(int i4, int i5, Intent intent) {
        String str = (String) this.f261a.get(Integer.valueOf(i4));
        if (str == null) {
            return false;
        }
        if (this.f264d.get(str) != null) {
            throw new ClassCastException();
        }
        this.f265e.remove(str);
        this.f266f.putParcelable(str, new e.a(intent, i5));
        return true;
    }
}
