package s2;

import a2.b;
import b1.c;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final b f2867a = new b(25);

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f2868b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f2869c = new LinkedHashSet();

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f2870d;

    public static void a(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                c.h(autoCloseable);
            } catch (Exception e4) {
                throw new RuntimeException(e4);
            }
        }
    }
}
