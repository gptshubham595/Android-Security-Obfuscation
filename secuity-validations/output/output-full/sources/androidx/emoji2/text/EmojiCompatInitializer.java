package androidx.emoji2.text;

import a1.d;
import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import androidx.lifecycle.u;
import androidx.lifecycle.w;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import m2.j;
import m2.k;
import m2.s;
import y2.a;
import y2.b;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements b {
    @Override // y2.b
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // y2.b
    public final Object b(Context context) {
        Object objB;
        s sVar = new s(new d(context));
        sVar.f2228b = 1;
        if (j.f2196k == null) {
            synchronized (j.f2195j) {
                try {
                    if (j.f2196k == null) {
                        j.f2196k = new j(sVar);
                    }
                } finally {
                }
            }
        }
        a aVarC = a.c(context);
        aVarC.getClass();
        synchronized (a.f3770e) {
            try {
                objB = aVarC.f3771a.get(ProcessLifecycleInitializer.class);
                if (objB == null) {
                    objB = aVarC.b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } finally {
            }
        }
        w wVarA = ((u) objB).a();
        wVarA.a(new k(this, wVarA));
        return Boolean.TRUE;
    }
}
