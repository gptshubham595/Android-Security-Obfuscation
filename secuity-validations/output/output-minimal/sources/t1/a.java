package t1;

import android.os.LocaleList;
import android.util.Log;
import java.util.ArrayList;
import java.util.Locale;
import u1.s;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a implements f {

    /* renamed from: a, reason: collision with root package name */
    private LocaleList f4886a;

    /* renamed from: b, reason: collision with root package name */
    private e f4887b;

    /* renamed from: c, reason: collision with root package name */
    private final s f4888c = new s();

    @Override // t1.f
    public e a() {
        LocaleList localeList = LocaleList.getDefault();
        synchronized (this.f4888c) {
            e eVar = this.f4887b;
            if (eVar != null && localeList == this.f4886a) {
                return eVar;
            }
            int size = localeList.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i5 = 0; i5 < size; i5++) {
                arrayList.add(new d(localeList.get(i5)));
            }
            e eVar2 = new e(arrayList);
            this.f4886a = localeList;
            this.f4887b = eVar2;
            return eVar2;
        }
    }

    @Override // t1.f
    public Locale b(String str) {
        Locale localeForLanguageTag = Locale.forLanguageTag(str);
        if (n.a(localeForLanguageTag.toLanguageTag(), "und")) {
            Log.e(b.f4889a, "The language tag " + str + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
        }
        return localeForLanguageTag;
    }
}
