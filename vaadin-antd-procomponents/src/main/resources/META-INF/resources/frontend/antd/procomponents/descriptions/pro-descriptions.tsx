import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ProDescriptions } from '@ant-design/pro-components';
import { omit, isNil } from 'lodash-es';
import { parseToFunction } from '../common/babel-util';
import { Button, ConfigProvider } from 'antd';
import { useThemeStore } from '../common/store/theme-store';

class AntdProDescriptionsElement extends ReactAdapterElement {
  protected override render(hooks: RenderHooks): ReactElement | null {
    const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
    const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

    const [tooltip, setTooltip] = hooks.useState<string>('tooltip');
    const [loading, setLoading] = hooks.useState<boolean>('loading');
    const [extra, setExtra] = hooks.useState<string>('extra');
    const [bordered, setBordered] = hooks.useState<boolean>('bordered');
    const [column, setColumn] = hooks.useState<number>('column');
    const [size, setSize] = hooks.useState<any>('size');
    const [layout, setLayout] = hooks.useState<any>('layout');
    const [colon, setColon] = hooks.useState<boolean>('colon');
    const [request, setRequest] = hooks.useState<any>('request');
    const [columns, setColumns] = hooks.useState<any>('columns');
    const [editable, setEditable] = hooks.useState<any>('editable');
    const [dataSource, setDataSource] = hooks.useState<any>('dataSource');
    // 子项
    const [items, setItems] = hooks.useState<any>('items');

    //console.log('items:', items);
    // 内容包装器
    //const contentWrapper = hooks.useContent('contentWrapper');

    // title
    const [hasTitle, setHasTitle] = hooks.useState<boolean>('hasTitle');
    const title = hasTitle == true ? hooks.useContent('titleWrapper') : null;

    // event
    const fireRequestErrorEvent = hooks.useCustomEvent<unknown>('proDescriptionsRequestError');
    const onRequestError = (e: any) => {
      fireRequestErrorEvent({});
    };

    // 子项处理
    let realItemList: any[] = [];
    if (items != null && items != undefined) {
      // 子项事件
      // const fireOptionChangeEvent = hooks.useCustomEvent<unknown>('checkCardOptionChange');
      for (let [index, item] of items.entries()) {
        // 保留除children之外的字段作为props
        const itemProps = omit(item, ['children']);
        // 处理 item.renderText
        itemProps.renderText = parseToFunction(itemProps.renderText);
        //console.log('renderText', itemProps.renderText);
        //console.log(itemProps.renderText);
        // 处理children
        const childNodes = this.#getChildNodesOfItem(item, hooks);
        //console.log('childNodes:', childNodes);
        // JSX ProDescriptions.Item实例创建
        let realItem = (
          <ProDescriptions.Item key={index} {...itemProps}>
            {childNodes}
          </ProDescriptions.Item>
        );
        realItemList.push(realItem);

        // 添加事件处理函数
        //  item['onChange'] = function (checked: boolean) {
        // fireOptionChangeEvent({ "index": index, "checked": checked });
        // }
      }
    }

    // columns 处理
    if (columns != null && columns != undefined) {
      // 子项事件
      for (let [index, column] of columns.entries()) {
        // render 处理
        if (column.renderWrapperId) {
          // 创建wrapper
          const renderWrapper = hooks.useContent('renderWrapper-' + column.valueWrapperId);
          column.render = () => {
            //console.log('renderWrapper rendering ....');
            return [<>custom render:{renderWrapper}</>];
          };
        }
      }
    }

    // columns.push({
    //   valueType: 'option',
    //   render: () => [
    //     <Button key="primary" type="primary">
    //       提交审核
    //     </Button>,
    //   ],
    // });

    //console.log('columns', columns);
    const globalTheme = useThemeStore((state: any) => state.theme);

    return (
      <ConfigProvider theme={globalTheme}>
        <ProDescriptions
          className={reactClassName}
          style={reactStyle}
          tooltip={tooltip}
          loading={loading}
          extra={extra}
          bordered={bordered}
          column={column}
          size={size}
          layout={layout}
          colon={colon}
          request={request}
          columns={columns}
          dataSource={dataSource}
          editable={editable}
          // reactNode
          title={title}
          // event
          onRequestError={onRequestError}>
          {realItemList}
        </ProDescriptions>
      </ConfigProvider>
    );
  }

  /**
   *     // todo 存在多个同名的 wrapper，会报错，只能显示最后一个。。使用一个约定的 id。。
   * @param item
   * @returns
   */
  #getChildNodesOfItem = function (item: any, hooks: RenderHooks) {
    //  if (isNil(item.children) ) {
    //   return null;
    //  }
    //console.log("item.children:", item.children)
    //console.log("typeof item.children:", typeof item.children)
    // if (typeof item.children == "string" || typeof item.children == "number") {
    // return item.children;
    // }
    //
    // console.log("item.valueWrapperId", item.valueWrapperId)
    if (item.valueWrapperId) {
      // 创建wrapper
      const valueWrapper = hooks.useContent('valueWrapper-' + item.valueWrapperId);
      return valueWrapper;
    } else {
      return item.children;
    }
  };
}

customElements.define('antd-pro-descriptions', AntdProDescriptionsElement);
