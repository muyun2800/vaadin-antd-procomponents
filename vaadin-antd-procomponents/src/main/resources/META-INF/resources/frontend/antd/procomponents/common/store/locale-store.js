import zhCN from 'antd/es/locale/zh_CN';
import enUS from 'antd/es/locale/en_US';

import { create } from "zustand";

const useLocaleStore = create(set => ({
    locale: zhCN,
    setLocale: (newLocale) => set(state => ({ locale: newLocale })),
    // setLocale: (newLocale) => set({ locale: newLocale }),
}));



export { useLocaleStore }