package c2;

import android.content.res.Configuration;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f1401a;

    /* renamed from: b, reason: collision with root package name */
    private Configuration f1402b;

    public b(boolean z4) {
        this.f1401a = z4;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(boolean z4, Configuration configuration) {
        this(z4);
        n.e(configuration, "newConfig");
        this.f1402b = configuration;
    }
}
